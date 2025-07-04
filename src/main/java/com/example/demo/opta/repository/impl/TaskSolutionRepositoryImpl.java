package com.example.demo.opta.repository.impl;

import com.example.demo.opta.repository.TaskSolutionRepository;
import com.example.demo.opta.solution.TaskSolution;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * @author yaochenguang
 */
@Service
public class TaskSolutionRepositoryImpl implements TaskSolutionRepository {

    @Override
    public TaskSolution findById(String uuid) {
        return null;
    }

    @Override
    public String save(TaskSolution taskSolution) {
        return UUID.randomUUID().toString();
    }

}
