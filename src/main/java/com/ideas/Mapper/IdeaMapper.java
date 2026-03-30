package com.ideas.Mapper;

import com.ideas.Entity.Ideas;
import com.ideas.Request.NewIdea;
import com.ideas.Response.RespIdea;
import org.springframework.stereotype.Component;

@Component
public class IdeaMapper {

    public static Ideas ReqDtoToEntity(NewIdea newIdea){
        Ideas idea = new Ideas();
        idea.setTitle(newIdea.getTitle());
        idea.setDescription(newIdea.getDescription());
        return idea;
    }

    public static RespIdea EntityToResDto(Ideas ideas){
        RespIdea idea1 = new RespIdea();
        idea1.setAuthorName(ideas.getAuthorName());
        idea1.setTitle(ideas.getTitle());
        idea1.setDescription(ideas.getDescription());
        idea1.setId(ideas.getId());
        idea1.setNumOfUpvotes(ideas.getNumOfUpvotes());
        return idea1;
    }



}
