package com.example.demo.opta.repository;

import com.example.demo.opta.solution.TaskSolution;

/**
 * 规划方案保存
 *
 * @author yaochenguang
 */
public interface TaskSolutionRepository {

    /**
     * 根据id获取规划结果
     *
     * @param uuid uuid
     * @return 解决方案
     */
    TaskSolution findById(String uuid);

    /**
     * 保存规划结果
     *
     * @param taskSolution 规划接通过
     * @return uuid
     */
    String save(TaskSolution taskSolution);

}
