package com.example.demo.opta;

import com.example.demo.opta.constraints.TaskConstraint;
import com.example.demo.opta.dto.DeviceDTO;
import com.example.demo.opta.dto.SubTaskDTO;
import com.example.demo.opta.entity.Device;
import com.example.demo.opta.entity.SubTask;
import com.example.demo.opta.solution.TaskSolution;
import com.example.demo.utils.BeanCopyUtil;
import com.google.common.collect.Lists;
import org.optaplanner.core.api.solver.Solver;
import org.optaplanner.core.api.solver.SolverFactory;
import org.optaplanner.core.config.solver.SolverConfig;
import org.springframework.util.CollectionUtils;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 排程规划静态方法类
 *
 * @author yaochenguang
 */
public class TaskPlanUtil {

    /**
     * @param deviceList  设备列表
     * @param subTaskList 待排程子任务列表
     * @return 返回map数组，key：deviceId，value：分配给该机器的子任务
     */
    public static Map<Integer, List<SubTaskDTO>> taskPlan(List<DeviceDTO> deviceList, List<SubTaskDTO> subTaskList) {
        SolverFactory<TaskSolution> solverFactory = SolverFactory.create(new SolverConfig()
                .withSolutionClass(TaskSolution.class)
                .withEntityClasses(SubTask.class, Device.class)
                .withConstraintProviderClass(TaskConstraint.class)
                .withTerminationSpentLimit(Duration.ofSeconds(5)));

        // Load the problem
        TaskSolution problem = new TaskSolution();
        problem.setSubTaskList(BeanCopyUtil.copyPropertiesList(subTaskList, SubTask.class));
        problem.setDeviceList(BeanCopyUtil.copyPropertiesList(deviceList, Device.class));
        Solver<TaskSolution> solver = solverFactory.buildSolver();
        TaskSolution solution = solver.solve(problem);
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

}
