package et.edu.aau.socialmediaproj.controller;

import et.edu.aau.socialmediaproj.client.JsonPlaceholderClient;
import et.edu.aau.socialmediaproj.dto.ExternalPostDTO;
import et.edu.aau.socialmediaproj.dto.PostRequestDTO;
import et.edu.aau.socialmediaproj.dto.PostResponseDTO;
import et.edu.aau.socialmediaproj.entity.Post;
import et.edu.aau.socialmediaproj.repository.PostRepository;
import et.edu.aau.socialmediaproj.service.PostService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;
    private final PostRepository postRepository; // Added for fetching local posts
    private final JsonPlaceholderClient externalClient; // Added for Feign

    public PostController(PostService postService, PostRepository postRepository, JsonPlaceholderClient externalClient) {
        this.postService = postService;
        this.postRepository = postRepository;
        this.externalClient = externalClient;
    }


    @PostMapping
    public ResponseEntity<PostResponseDTO> createPost(
            org.springframework.security.core.Authentication authentication,
            @Valid @RequestBody PostRequestDTO dto) {

        String username = authentication.getName();
        return ResponseEntity.status(HttpStatus.CREATED).body(postService.createPost(username, dto));
    }

    @PostMapping("/{postId}/comments")
    public ResponseEntity<String> addComment(
            @PathVariable Long postId,
            @Valid @RequestBody et.edu.aau.socialmediaproj.dto.CommentRequestDTO dto) {

        postService.addCommentToPost(postId, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Comment added successfully!");
    }
  @GetMapping("/local")
    public ResponseEntity<java.util.List<PostResponseDTO>> getLocalPosts() {

        java.util.List<Post> rawPosts = postRepository.findAll();

        java.util.List<PostResponseDTO> cleanPosts = rawPosts.stream()
                .map(post -> new PostResponseDTO(
                        post.getId(),
                        post.getContent(),
                        post.getUser().getUsername()
                ))
                .toList();


        return ResponseEntity.ok(cleanPosts);
    }


    @GetMapping("/external/{id}")
    public ResponseEntity<ExternalPostDTO> getExternalPost(@PathVariable Long id) {
        ExternalPostDTO externalPost = externalClient.getExternalPost(id);
        return ResponseEntity.ok(externalPost);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePost(
            @PathVariable Long id,
            org.springframework.security.core.Authentication authentication) {

        postService.deletePost(id, authentication.getName());
        return ResponseEntity.ok("Post deleted successfully.");
    }
}