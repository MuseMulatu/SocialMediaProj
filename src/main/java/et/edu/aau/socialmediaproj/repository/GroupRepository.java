package et.edu.aau.socialmediaproj.repository;

import et.edu.aau.socialmediaproj.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GroupRepository extends JpaRepository<Group, Long> {
}