package com.ideas.Controller;

import com.ideas.Request.NewIdea;
import com.ideas.Response.RespIdea;
import com.ideas.Service.IdeaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
public class IdeaController {

    @Autowired
    private IdeaService service;

    @PostMapping("/ideas")
    ResponseEntity<RespIdea> addIdea(@RequestBody NewIdea newIdea){
        log.info("Received request to add new Idea");
        RespIdea respIdea = service.addIdea(newIdea);
        log.info("Idea added successfully");
        return new ResponseEntity<>(respIdea, HttpStatus.CREATED);
    }

    @GetMapping("/ideas")
    ResponseEntity<List<RespIdea>> getAllIdeas(){
        log.info("Received request to get all Ideas");
        List<RespIdea> respIdeas = service.getAllIdeas();
        log.info("Ideas retrieved successfully");
        return new ResponseEntity<>(respIdeas, HttpStatus.OK);
    }

    @PatchMapping("/ideas/{id}/upvote")
    ResponseEntity<RespIdea> toggleUpVote(@PathVariable Long id){
        log.info("Received request to toggle Idea vote");
        RespIdea idea = service.toggleUpVote(id);
        log.info("Idea updated successfully");
        return new ResponseEntity<>(idea, HttpStatus.OK);
    }

    @PatchMapping("/ideas/{id}/downvote")
    ResponseEntity<RespIdea> toggleDownVote(@PathVariable Long id){
        log.info("Received request to toggle Idea vote");
        RespIdea idea = service.toggleDownVote(id);
        log.info("Idea updated successfully");
        return new ResponseEntity<>(idea, HttpStatus.OK);
    }

    @DeleteMapping("/ideas/{id}")
    ResponseEntity<RespIdea> deleteIdea(@PathVariable Long id){
        log.info("Received request to delete Idea");
        RespIdea response = service.delete(id);
        log.info("Idea removed successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


}
