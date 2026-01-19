package com.example.dev69.softwareengineer.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request body for creating a Software Engineer")
public class SoftwareEngineerCreateRequest {

    @Schema(example = "Alice")
    private String name;

    @Schema(example = "Java, Spring Boot, PostgreSQL")
    private String techStack;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTechStack() {
        return techStack;
    }

    public void setTechStack(String techStack) {
        this.techStack = techStack;
    }
}
