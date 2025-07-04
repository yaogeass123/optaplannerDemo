package com.example.demo.opta.impl;

import com.example.demo.opta.TaskPlanService;
import com.example.demo.opta.dto.DeviceDTO;
import com.example.demo.opta.dto.SubTaskDTO;
import com.example.demo.opta.entity.Device;
import com.example.demo.opta.entity.SubTask;
import com.example.demo.opta.repository.TaskSolutionRepository;
import com.example.demo.opta.solution.TaskSolution;
import com.example.demo.utils.BeanCopyUtil;
import com.google.common.collect.Lists;
import jakarta.annotation.Resource;
import org.optaplanner.core.api.solver.SolverManager;
import org.optaplanner.core.api.solver.SolverStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 基于springboot的规划算法实现
 *
 * @author yaochenguang
 */
@Service
public class TaskPlanServiceImpl implements TaskPlanService {

    @Resource
    private SolverManager<TaskSolution, String> solverManager;

    @Resource
    private TaskSolutionRepository repository;


    @Override
    public String solve(List<DeviceDTO> deviceList, List<SubTaskDTO> subTaskList) {
        TaskSolution problem = new TaskSolution();
        problem.setSubTaskList(BeanCopyUtil.copyPropertiesList(subTaskList, SubTask.class));
        problem.setDeviceList(BeanCopyUtil.copyPropertiesList(deviceList, Device.class));
        String uuid = this.save(problem);
        //开始
        solverManager.solveAndListen(uuid, this::findById, this::save);
        return uuid;
    }

    @Override
    public void stop(String uuid) {
        solverManager.terminateEarly(uuid);
    }

    @Override
    public SolverStatus getPlanStatus(String uuid) {
        return solverManager.getSolverStatus(uuid);
    }

    @Override
    public Map<Integer, List<SubTaskDTO>> getTaskPlanResult(String uuid) {
//        SolverStatus solverStatus = getPlanStatus(uuid);
        TaskSolution solution = repository.findById(uuid);
        Map<Integer, List<SubTaskDTO>> resultMap = new HashMap<>();
        solution.getDeviceList().forEach(o -> {
            if (CollectionUtils.isEmpty(o.getSubTaskList())) {
                resultMap.put(o.getDeviceId(), Lists.newArrayList());
            } else {
                resultMap.put(o.getDeviceId(), o.getSubTaskList().stream().map(t -> {
                    SubTaskDTO result = BeanCopyUtil.copyProperties(t, SubTaskDTO.class);
                    result.setDeviceId(t.getDevice().getDeviceId());
                    return result;
                }).toList());
            }
        });
        return resultMap;
    }

    private TaskSolution findById(String uuid) {
        return repository.findById(uuid);
    }

    private String save(TaskSolution taskSolution) {
        return repository.save(taskSolution);
    }

}
