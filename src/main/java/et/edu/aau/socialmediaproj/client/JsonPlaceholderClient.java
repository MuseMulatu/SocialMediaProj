package et.edu.aau.socialmediaproj.client;

import et.edu.aau.socialmediaproj.dto.ExternalPostDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "jsonplaceholder", url = "https://jsonplaceholder.typicode.com")
public interface JsonPlaceholderClient {

    @GetMapping("/posts/{id}")
    ExternalPostDTO getExternalPost(@PathVariable("id") Long id);
}