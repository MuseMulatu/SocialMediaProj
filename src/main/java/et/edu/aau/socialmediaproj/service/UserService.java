package et.edu.aau.socialmediaproj.service;

import et.edu.aau.socialmediaproj.dto.UserRegistrationDTO;
import et.edu.aau.socialmediaproj.dto.UserResponseDTO;
import et.edu.aau.socialmediaproj.entity.Profile;
import et.edu.aau.socialmediaproj.entity.User;
import et.edu.aau.socialmediaproj.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // The Bouncer's hashing tool

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDTO registerUser(UserRegistrationDTO dto) {
        if (userRepository.existsByUsername(dto.username())) {
            throw new RuntimeException("Username is already taken!");
        }

        User user = new User();
        user.setUsername(dto.username());
        user.setPassword(passwordEncoder.encode(dto.password())); // Hash the password!

        Profile profile = new Profile();
        profile.setBio(dto.bio());
        profile.setAvatarUrl(dto.avatarUrl());
        user.setProfile(profile); // Links the OneToOne relationship

        User savedUser = userRepository.save(user);
        return new UserResponseDTO(savedUser.getId(), savedUser.getUsername(), profile.getBio(), profile.getAvatarUrl());
    }
}