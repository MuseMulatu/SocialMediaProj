package et.edu.aau.socialmediaproj.repository;

import et.edu.aau.socialmediaproj.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
}