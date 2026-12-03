package com.techteach.portal.course;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class CourseCatalogSeeder {
    @Bean
    ApplicationRunner seedCourses(CourseRepository courses) {
        return args -> {
            List<Course> catalog = List.of(
                    new Course("ui-design", "UI Design Essentials: From Wireframe to Prototype", "Sarah Mitchell", "Design", "Beginner", 4900, 24, 8, "4.9", "Design a polished interface with a clear, repeatable process.", true),
                    new Course("react", "Modern React & the Art of Building for the Web", "Daniel Park", "Development", "Intermediate", 7900, 32, 12, "4.8", "Build accessible, component-driven web experiences using React.", true),
                    new Course("productivity", "The Creative Mind: Focus, Flow & Productivity", "Amara Johnson", "Wellbeing", "All levels", 0, 18, 5, "4.9", "A practical toolkit to protect your focus and make room for creative work.", true),
                    new Course("data", "Data Storytelling with Python & Pandas", "Marcus Lee", "Data", "Intermediate", 5900, 28, 10, "4.7", "Turn real-world datasets into clear, compelling visual stories.", true),
                    new Course("brand", "Build a Brand People Remember", "Nina Patel", "Design", "Beginner", 3900, 20, 7, "4.8", "Find your point of view and create a brand identity with intention.", true),
                    new Course("typescript", "TypeScript in Practice: Safer Apps, Better Teams", "Theo Williams", "Development", "Intermediate", 6900, 26, 9, "4.9", "Bring confidence and clarity to everyday JavaScript projects.", true),
                    new Course("web-programming", "Full-Stack Web Programming: Build Modern Websites", "Jordan Kim", "Web Programming", "Beginner", 6900, 36, 14, "4.9", "Create responsive websites, connect APIs and databases, and deploy a project.", true),
                    new Course("3d-graphics", "3D Graphics & Animation with Blender", "Riley Chen", "3D Graphics", "Beginner", 5900, 28, 11, "4.8", "Learn 3D modeling, materials, lighting, and animation by creating a scene.", true),
                    new Course("android", "Android App Development with Kotlin", "Priya Nair", "Android", "Beginner", 7900, 30, 12, "4.9", "Build an Android app with Kotlin, modern layouts, navigation, and local data.", true),
                    new Course("ai-learning", "AI & Machine Learning: Learn by Building", "Sam Rivera", "AI & Machine Learning", "Beginner", 8900, 32, 13, "4.9", "Understand core AI ideas, responsible use, and build your first models.", true),
                    new Course("python", "Python Programming: From Basics to Real Projects", "Avery Brooks", "Python", "Beginner", 5900, 30, 10, "4.9", "Learn Python fundamentals and use them to automate tasks and build projects.", true),
                    new Course("csharp", "C# & .NET: Build Your First Application", "Noah Patel", "C# & .NET", "Beginner", 7900, 34, 13, "4.8", "Learn C# fundamentals and create an application with .NET.", true)
            );
            for (Course course : catalog) {
                if (!courses.existsById(course.getId())) {
                    courses.save(course);
                }
            }
        };
    }
}
