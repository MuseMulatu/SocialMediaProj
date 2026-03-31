package et.edu.aau.socialmediaproj.dto;

public record UserResponseDTO(
        Long id,
        String username,
        String bio,
        String avatarUrl
) {}