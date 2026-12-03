# TechTeach Backend

This guide covers only the Spring Boot API in this directory.

## Requirements

- JDK 25 or newer (the Java 25 LTS release; the Maven build targets Java 25).
- Apache Maven 3.8 or newer. Maven 3.10.2 is available at `C:\intern subhojit\apache-maven-3.10.2`.
- Node.js is needed only to serve the static frontend with `npx serve`.
- PostgreSQL is optional; the default local database is H2.

No separate provider SDK download is required. The frontend loads Google's and Facebook's official JavaScript SDKs when a user opens social sign-in.

## Implemented backend features

- Student and teacher password registration and login; teacher access requires administrator approval.
- Google and Facebook social sign-in, with JWT bearer tokens for API access.
- Course catalog reads, student cart and enrollments.
- Razorpay order creation, payment verification, and signed webhook processing.
- Flyway database migrations; H2 by default and PostgreSQL through the `postgres` profile.
- Administrator sign-in and a frontend dashboard for reviewing and approving teacher accounts.

Course authoring and media storage, lesson content/progress, reviews, quizzes, certificates, and live sessions are not implemented as persistent backend features yet. Some are represented by frontend previews.

## Run locally

From PowerShell:

```powershell
cd "C:\intern subhojit\backend"
$jwtBytes = New-Object byte[] 48
$rng = [Security.Cryptography.RandomNumberGenerator]::Create()
$rng.GetBytes($jwtBytes)
$env:JWT_SECRET = [Convert]::ToBase64String($jwtBytes)
$rng.Dispose()
mvn spring-boot:run
```

If `mvn` is not on `PATH`, run the Maven installation directly:

```powershell
& "C:\intern subhojit\apache-maven-3.10.2\bin\mvn.cmd" spring-boot:run
```

The API base address is `http://127.0.0.1:8080/api`. The API refuses to start without a JWT secret of at least 32 bytes. Keep the generated value private and reuse the same value while the server is running.

The default H2 database is stored under `backend\data`. Flyway applies new migrations automatically, including `V3__add_social_identities.sql`; do not edit migrations that have already been applied.

To serve the frontend, open a second PowerShell window:

```powershell
npx --yes serve "C:\intern subhojit" --listen 8766
```

Open `http://127.0.0.1:8766/`. Do not use a `file://` URL. The backend's default CORS origin is this local address.

## Configure social sign-in

Google and Facebook provider credentials must be created manually in their developer consoles. Provider sign-in remains unavailable until both the provider and frontend settings below are configured.

### Google

1. Create a Google OAuth client ID for a Web application.
2. Add `http://127.0.0.1:8766` to its authorized JavaScript origins. Add your production website origin before deployment.
3. Set the client ID in both places:

```powershell
$env:GOOGLE_CLIENT_ID = "your-google-client-id.apps.googleusercontent.com"
```

In the root `index.html`, set `window.TECHTEACH_SOCIAL_CONFIG.googleClientId` to the same client ID. This client ID is public; do not put a client secret in frontend code.

### Facebook

1. Create and configure a Facebook app with the Facebook Login product.
2. Add the local website domain/origin and production website domain in the app settings. Request `public_profile` and `email`.
3. Set the app ID and secret in the backend process:

```powershell
$env:FACEBOOK_APP_ID = "your-facebook-app-id"
$env:FACEBOOK_APP_SECRET = "your-facebook-app-secret"
```

Set `window.TECHTEACH_SOCIAL_CONFIG.facebookAppId` in the root `index.html` to the app ID. The app secret must remain on the backend and must never be copied into frontend files or committed.

Restart the backend after setting environment variables. The backend needs outbound HTTPS access to Google's signing keys and Facebook's Graph API to verify provider credentials.

New social accounts can be students or teachers. Teacher accounts remain pending administrator approval, just like password registrations. Google accounts with a verified email can be linked to an existing account with the same email, except an account created from an unverified Facebook email; that exception prevents the unverified address from becoming an account-takeover path. Facebook does not provide a verified-email claim to this integration, so an existing email collision is rejected rather than automatically linked; users can still sign in with their existing TechTeach account.

The endpoint used by the frontend is:

```text
POST /api/auth/social
Content-Type: application/json

{
  "provider": "GOOGLE",
  "role": "STUDENT",
  "credential": "<provider credential>"
}
```

Use `FACEBOOK` for the provider value when sending a Facebook access token. The frontend sends the provider credential to the backend for verification; it is not saved as the user's TechTeach session token.

## Optional configuration

Spring Boot does not load `.env` files automatically. Set variables in the same PowerShell window that starts Maven.

### Administrator bootstrap

Set both values before starting the API:

```powershell
$env:ADMIN_EMAIL = "admin@example.com"
$env:ADMIN_PASSWORD = "use-a-unique-password-at-least-12-characters"
```

After the API starts, choose **Sign in → Admin sign in** in the frontend. The administrator dashboard lists pending teacher applications and lets an administrator approve them.

### Razorpay test checkout

No Razorpay SDK download is required; the browser loads Razorpay Checkout.js from Razorpay's CDN. Create a Razorpay account and use its test keys first. Set these values before starting the API:

```powershell
$env:RAZORPAY_KEY_ID = "rzp_test_..."
$env:RAZORPAY_KEY_SECRET = "..."
$env:RAZORPAY_WEBHOOK_SECRET = "..."
```

Real webhooks require a public HTTPS endpoint at `/api/payments/webhook`; configure Razorpay to send `payment.captured` and `payment.failed` events. Never use live credentials for local testing.

### PostgreSQL

Create a database named `techteach`, then start with:

```powershell
$env:SPRING_PROFILES_ACTIVE = "postgres"
$env:DATABASE_URL = "jdbc:postgresql://localhost:5432/techteach"
$env:DATABASE_USERNAME = "postgres"
$env:DATABASE_PASSWORD = "your-local-database-password"
```

Use a private password and a managed secret store in deployed environments.

## API smoke check

After startup, request the public course catalog:

```powershell
Invoke-RestMethod "http://127.0.0.1:8080/api/courses"
```

Check the frontend at `http://127.0.0.1:8766/`. If authentication or payment requests fail, confirm that the backend is running with the same JWT/provider variables and that the browser origin matches `FRONTEND_ORIGIN`.

## Remaining work before a production launch

1. Build persisted teacher course-authoring, lesson/content management, and secure media storage.
2. Implement lesson completion/progress, reviews, quizzes, and certificate issuance.
3. Replace preview-only live sessions and frontend sample data with backend APIs.
4. Configure provider apps for the real production domain and test consent/collision cases.
5. Add account recovery/email verification, API rate limits, production logging/monitoring, backups, and deployment secrets.
6. Configure a public HTTPS payment webhook and test the complete checkout lifecycle in Razorpay's test mode.
