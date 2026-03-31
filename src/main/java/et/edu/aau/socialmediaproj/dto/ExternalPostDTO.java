package et.edu.aau.socialmediaproj.dto;

public record ExternalPostDTO(
        Long id,
        Long userId,
        String title,
        String body
) {}