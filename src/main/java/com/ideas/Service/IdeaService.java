package com.ideas.Service;

import com.ideas.Entity.Ideas;
import com.ideas.Entity.Users;
import com.ideas.Mapper.IdeaMapper;
import com.ideas.Repository.IdeaRepo;
import com.ideas.Repository.UserRepo;
import com.ideas.Request.NewIdea;
import com.ideas.Response.RespIdea;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class IdeaService {



    @Autowired
    private IdeaRepo repo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private IdeaMapper mapper;

    public String getUsername() {
        if (SecurityContextHolder.getContext().getAuthentication() == null) {
            throw new RuntimeException("No authenticated user");
        }
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    public RespIdea addIdea(NewIdea newIdea){
        log.info("Finding user details");
        String username = getUsername();
        Users user = userRepo.findByUsername(username);
        log.debug("Validating User details ");
        if(user==null){
            log.warn("User details not found");
            throw new RuntimeException("User not found");
        }
        log.info("User details validated successfully");
        log.info("Creating new Idea");
        Ideas idea = IdeaMapper.ReqDtoToEntity(newIdea);
        idea.setAuthorName(username);
        log.info("New Idea created successfully");
        idea.setUser(user);
        idea = repo.save(idea);
        log.info("New Added  successfully");
        return IdeaMapper.EntityToResDto(idea);
    }

    public List<RespIdea> getAllIdeas(){
        log.info("Finding Saved Idea details");
        List<Ideas> ideas = repo.findAll();
        log.debug("Validating Ideas details");
        if(ideas.isEmpty()){
            log.warn("Ideas details not found");
            throw new RuntimeException("Ideas not found");
        }
        log.info("Saved Ideas Validated successfully");
        return ideas
                .stream()
                .map(IdeaMapper :: EntityToResDto)
                .collect(Collectors.toList());
    }

    public RespIdea toggleUpVote(Long id){
        log.info("Finding idea details");
        Ideas idea = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Ideas not found"));
        log.info("Idea details found successfully");
         idea.setNumOfUpvotes(idea.getNumOfUpvotes() + 1);
        log.info("Added Vote");
     log.info("Idea details toggled successfully");
     repo.save(idea);
     log.info("Idea details saved successfully");
     return IdeaMapper.EntityToResDto(idea);
    }

    public RespIdea toggleDownVote(Long id){
        log.info("Finding idea details");
        Ideas idea = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Ideas not found"));
        log.info("Idea details found successfully");
        if (idea.getNumOfUpvotes() > 0) {
            idea.setNumOfUpvotes(idea.getNumOfUpvotes() - 1);
        }
        log.info("Removed Vote");
        log.info("Idea details toggled successfully");
        repo.save(idea);
        log.info("Idea details saved successfully");
        return IdeaMapper.EntityToResDto(idea);
    }

    public RespIdea delete(Long id){
        log.info("Finding user details");
        String username = getUsername();

        Users user = userRepo.findByUsername(username);
        log.debug("Validating User details ");
        if(user==null){
            log.warn("User details not found");
            throw new RuntimeException("User not found");
        }
        log.info("User details validated successfully");
        log.info("Finding Idea Details");
        Ideas idea = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Ideas not found"));
        log.info("Idea details found successfully");
        if (!idea.getUser().getUsername().equals(username)) {
            throw new RuntimeException("Unauthorized");
        }
        repo.delete(idea);
        log.info("Idea details deleted successfully");
        return IdeaMapper.EntityToResDto(idea);
    }
}
