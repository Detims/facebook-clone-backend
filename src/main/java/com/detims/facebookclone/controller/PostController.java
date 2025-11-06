package com.detims.facebookclone.controller;

import com.detims.facebookclone.model.Post;
import com.detims.facebookclone.service.PostService;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Map;

@CrossOrigin(value = "http://localhost:3000")
@RestController
@RequestMapping("/api/v1/post")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping
    public Post addPost(@RequestParam Map<String, String> requestParams) throws Exception {
        String strPost = requestParams.get("post");
        String email = requestParams.get("email");
        String name = requestParams.get("name");
        String file = requestParams.get("file");
        String profilePicture = requestParams.get("profilePicture");

        Post post = Post.builder()
                .file(file)
                .name(name)
                .email(email)
                .post(strPost)
                .profilePicture(profilePicture)
                .timeStamp(new Date().toString())
                .build();

        return postService.addPost(post);
    }

    @GetMapping
    public List<Post> getPost() {
        return postService.getPost();
    }
}
