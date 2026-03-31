package et.edu.aau.socialmediaproj.repository;

import et.edu.aau.socialmediaproj.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}