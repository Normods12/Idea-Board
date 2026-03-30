package com.ideas.Repository;

import com.ideas.Entity.Ideas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IdeaRepo extends JpaRepository<Ideas,Long> {
}
