package et.edu.aau.socialmediaproj.dto;

import jakarta.validation.constraints.NotBlank;

public record CommentRequestDTO(
        @NotBlank(message = "Comment cannot be empty")
        String text
) {}