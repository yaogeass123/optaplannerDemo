package com.example.demo.opta;

import com.example.demo.opta.entity.Device;
import com.example.demo.opta.entity.SubTask;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 排程规划静态方法类
 *
 * @author yaochenguang
 */
public class TaskPlanApi {

    /**
     * @param deviceList  设备列表
     * @param subTaskList 待排程子任务列表
     * @return 返回map数组，key：deviceId，value：分配给该机器的子任务
     */
    public static Map<Integer, List<SubTask>> taskPlan(List<Device> deviceList, List<SubTask> subTaskList) {
        return new HashMap<>();
    }

}
