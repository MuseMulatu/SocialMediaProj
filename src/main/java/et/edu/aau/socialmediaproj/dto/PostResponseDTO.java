package et.edu.aau.socialmediaproj.dto;

public record PostResponseDTO(
        Long id,
        String content,
        String authorUsername
) {}