package com.detims.facebookclone.service;

import com.detims.facebookclone.entity.PostEntity;
import com.detims.facebookclone.model.Post;
import com.detims.facebookclone.repository.PostEntityRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {

    private PostEntityRepository postEntityRepository;

    public PostServiceImpl(PostEntityRepository postEntityRepository) {
        this.postEntityRepository = postEntityRepository;
    }

    @Override
    public Post addPost(Post post) throws Exception {
        try {
            PostEntity postEntity = new PostEntity();
            BeanUtils.copyProperties(post, postEntity);

            if(post.getFile() != null && !post.getFile().equalsIgnoreCase("null"))
                postEntity.setImage(post.getFile());
            else
                postEntity.setImage(null);

            postEntity = postEntityRepository.save(postEntity);
            post.setId(postEntity.getId());
            post.setFile(null);
            post.setImage(postEntity.getImage());

        } catch (Exception e) {
            throw new Exception("Could not save Post: "+ e);
        }
        return post;
    }

    @Override
    public List<Post> getPost() {
        return postEntityRepository.findAll()
                .stream()
                .map(pe -> Post.builder()
                        .id(pe.getId())
                        .timeStamp(pe.getTimeStamp())
                        .email(pe.getEmail())
                        .name(pe.getName())
                        .post(pe.getPost())
                        .image(pe.getImage())
                        .profilePicture(pe.getProfilePicture())
                        .build()
                )
                .collect(Collectors.toList());
        // If you're on Java 16+, you can use: .toList()
    }
}
