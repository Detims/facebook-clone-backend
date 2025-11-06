package com.detims.facebookclone.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Post {

    private UUID id;
    private String post;
    private String name;
    private String email;
    private String image;
    private String profilePicture;
    private String timeStamp;
    private String file;
}
