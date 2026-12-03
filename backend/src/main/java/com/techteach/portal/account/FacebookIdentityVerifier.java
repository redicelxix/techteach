package com.techteach.portal.account;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.BAD_GATEWAY;
import static org.springframework.http.HttpStatus.UNAUTHORIZED;

@Component
public class FacebookIdentityVerifier implements SocialIdentityVerifier {
    private final String appId;
    private final String appSecret;
    private final RestClient restClient = RestClient.create("https://graph.facebook.com");

    public FacebookIdentityVerifier(@Value("${app.social.facebook-app-id:}") String appId,
                                    @Value("${app.social.facebook-app-secret:}") String appSecret) {
        this.appId = appId;
        this.appSecret = appSecret;
    }

    @Override
    public SocialProvider provider() {
        return SocialProvider.FACEBOOK;
    }

    @Override
    public VerifiedSocialProfile verify(String credential) {
        if (appId.isBlank() || appSecret.isBlank()) {
            throw new IllegalStateException("Set FACEBOOK_APP_ID and FACEBOOK_APP_SECRET to enable Facebook sign-in.");
        }
        try {
            JsonNode debug = restClient.get()
                    .uri(uriBuilder -> uriBuilder.path("/debug_token")
                            .queryParam("input_token", credential)
                            .queryParam("access_token", appId + "|" + appSecret)
                            .build())
                    .retrieve()
                    .body(JsonNode.class);
            JsonNode tokenData = debug == null ? null : debug.path("data");
            if (tokenData == null || !tokenData.path("is_valid").asBoolean()
                    || !appId.equals(tokenData.path("app_id").asText())) {
                throw new ResponseStatusException(UNAUTHORIZED, "Facebook sign-in credential is invalid or expired.");
            }
            String subject = tokenData.path("user_id").asText();
            JsonNode profile = restClient.get()
                    .uri("/me?fields=id,name,email")
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + credential)
                    .retrieve()
                    .body(JsonNode.class);
            if (profile == null || subject.isBlank() || !subject.equals(profile.path("id").asText())) {
                throw new ResponseStatusException(UNAUTHORIZED, "Facebook did not provide a usable account profile.");
            }
            String email = profile.path("email").asText();
            if (email.isBlank()) {
                throw new ResponseStatusException(UNAUTHORIZED,
                        "Facebook did not provide an email address. Grant the email permission and try again.");
            }
            return new VerifiedSocialProfile(subject, profile.path("name").asText(), email, false);
        } catch (ResponseStatusException exception) {
            throw exception;
        } catch (RestClientResponseException exception) {
            throw new ResponseStatusException(UNAUTHORIZED, "Facebook rejected the sign-in credential.");
        } catch (RestClientException exception) {
            throw new ResponseStatusException(BAD_GATEWAY, "Facebook could not verify the sign-in right now.");
        }
    }
}
