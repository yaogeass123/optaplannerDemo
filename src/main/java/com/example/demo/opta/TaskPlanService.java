package com.example.demo.opta;

import com.example.demo.opta.dto.DeviceDTO;
import com.example.demo.opta.dto.SubTaskDTO;
import org.optaplanner.core.api.solver.SolverStatus;

import java.util.List;
import java.util.Map;

/**
 * 基于springboot的规划算法接口类
 *
 * @author yaochenguang
 */
public interface TaskPlanService {

    /**
     * 创建规划问题并开始
     *
     * @param deviceList  设备列表
     * @param subTaskList 子任务列表
     * @return uuid
     */
    String solve(List<DeviceDTO> deviceList, List<SubTaskDTO> subTaskList);

    /**
     * 停止规划计算
     *
     * @param uuid uuid
     */
    void stop(String uuid);

    /**
     * 获取规划计算状态
     *
     * @param uuid uuid
     * @return 状态结果 {@link SolverStatus}
     */
    SolverStatus getPlanStatus(String uuid);

    /**
     * 获取规划结果
     *
     * @param uuid uuid
     * @return 规划结果，key：deviceId，value：分配给该机器的子任务
     */
    Map<Integer, List<SubTaskDTO>> getTaskPlanResult(String uuid);

}
