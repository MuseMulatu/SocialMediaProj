package et.edu.aau.socialmediaproj.repository;

import et.edu.aau.socialmediaproj.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
}