package et.edu.aau.socialmediaproj.service;

import et.edu.aau.socialmediaproj.dto.PostRequestDTO;
import et.edu.aau.socialmediaproj.dto.PostResponseDTO;
import et.edu.aau.socialmediaproj.entity.Post;
import et.edu.aau.socialmediaproj.entity.User;
import et.edu.aau.socialmediaproj.repository.PostRepository;
import et.edu.aau.socialmediaproj.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;

@Service
@Transactional
public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final RestClient restClient;

    public PostService(PostRepository postRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.restClient = RestClient.create(); // Modern way to make external API calls
    }

    public PostResponseDTO createPost(String username, PostRequestDTO dto) {

        try {

            String containsProfanity = restClient.get()
                    .uri("https://www.purgomalum.com/service/containsprofanity?text={text}", dto.content())
                    .retrieve()
                    .body(String.class);

            if ("true".equals(containsProfanity)) {
                throw new RuntimeException("Post rejected by Content Moderation API: Inappropriate language detected.");
            }
        } catch (org.springframework.web.client.RestClientException e) {
            throw new RuntimeException("Could not verify post content with moderation service.");
        }

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = new Post();
        post.setContent(dto.content());
        user.addPost(post);

        Post savedPost = postRepository.save(post);
        return new PostResponseDTO(savedPost.getId(), savedPost.getContent(), user.getUsername());
    }

    public void addCommentToPost(Long postId, et.edu.aau.socialmediaproj.dto.CommentRequestDTO dto) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        et.edu.aau.socialmediaproj.entity.Comment comment = new et.edu.aau.socialmediaproj.entity.Comment();
        comment.setText(dto.text());
        post.addComment(comment);

        postRepository.save(post);
    }

    public void deletePost(Long postId, String currentUsername) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        boolean isOwner = post.getUser().getUsername().equals(currentUsername);
        boolean isAdmin = currentUsername.equals("muse_admin"); // Hardcoded admin for simplicity

        if (!isOwner && !isAdmin) {

            throw new RuntimeException("Unauthorized: You can only delete your own posts unless you are an Admin.");
        }

        postRepository.delete(post);
    }
}