package com.ideas.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RespIdea {
    private Long id;
    private String title;
    private String description;
    private String authorName;
    private int numOfUpvotes=0;
}
