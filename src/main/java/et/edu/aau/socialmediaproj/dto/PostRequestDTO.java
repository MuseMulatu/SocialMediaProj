package et.edu.aau.socialmediaproj.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PostRequestDTO(

        @NotBlank(message = "Post content cannot be empty")
        @Size(max = 280, message = "Post content cannot exceed 280 characters")
        String content
) {}