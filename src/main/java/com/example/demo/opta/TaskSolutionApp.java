package com.example.demo.opta;

import com.example.demo.opta.constraints.TaskConstraint;
import com.example.demo.opta.dto.ActionDTO;
import com.example.demo.opta.dto.DeviceAbilityDTO;
import com.example.demo.opta.dto.NodeDTO;
import com.example.demo.opta.entity.Device;
import com.example.demo.opta.entity.SubTask;
import com.example.demo.opta.enums.ActionTypeEnum;
import com.example.demo.opta.enums.NodeTypeEnum;
import com.example.demo.opta.solution.TaskSolution;
import com.google.common.collect.Lists;
import org.optaplanner.core.api.solver.Solver;
import org.optaplanner.core.api.solver.SolverFactory;
import org.optaplanner.core.config.solver.SolverConfig;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class TaskSolutionApp {


    public static void main(String[] args) {
        SolverFactory<TaskSolution> solverFactory = SolverFactory.create(new SolverConfig()

                .withSolutionClass(TaskSolution.class)
                .withEntityClasses(SubTask.class, Device.class)
                .withConstraintProviderClass(TaskConstraint.class)

//                .withPhases(new ExhaustiveSearchPhaseConfig(), new LocalSearchPhaseConfig())
//                .withPhases(new ConstructionHeuristicPhaseConfig(), new LocalSearchPhaseConfig())
                // The solver runs only for 5 seconds on this small dataset.
                // It's recommended to run for at least 5 minutes ("5m") otherwise.
                .withTerminationSpentLimit(Duration.ofSeconds(10)));

        // Load the problem
        TaskSolution problem = generateDemoData();
        Solver<TaskSolution> solver = solverFactory.buildSolver();
        TaskSolution solution = solver.solve(problem);
        print(solution);
    }

    private static TaskSolution generateDemoData() {
        //假定
        //1号口1号缓存台坐标：1，1，0
        //1号口2号缓存台坐标：1，2，0
        //1号口扫码点id：1，11，0
        //1号口1巷道入库缓存台：1，7，0
        //1号口2巷道入库缓存台：1，9，0
        //1巷道库位：1000，1000，0
        //2巷道库位：2000，2000，0
        Device rgv = new Device(1, "RGV1", "RGV1");
        rgv.getDeviceAbilitySet().add(new DeviceAbilityDTO(1, 2, physicalNode(1, 1, 0), scanNode(1, 11, 0)));
        rgv.getDeviceAbilitySet().add(new DeviceAbilityDTO(1, 2, physicalNode(1, 2, 0), scanNode(1, 11, 0)));
        rgv.getDeviceAbilitySet().add(new DeviceAbilityDTO(1, 2, scanNode(1, 11, 0), physicalNode(1, 7, 0)));
        rgv.getDeviceAbilitySet().add(new DeviceAbilityDTO(1, 2, scanNode(1, 11, 0), physicalNode(1, 9, 0)));

        Device stacker1 = new Device(2, "STACKER1", "STACKER1");
        stacker1.getDeviceAbilitySet().add(new DeviceAbilityDTO(2, 2, physicalNode(1, 7, 0), physicalNode(1000, 1000, 0)));

        Device stacker2 = new Device(3, "STACKER2", "STACKER2");
        stacker2.getDeviceAbilitySet().add(new DeviceAbilityDTO(3, 2, physicalNode(1, 9, 0), physicalNode(2000, 2000, 0)));

        //生成n子任务
        List<SubTask> subTaskList = Lists.newArrayList();
        SubTask rk1 = new SubTask(1, "RK1-1", "RK1-1", 1, "RK1", "Rk1", 1,
                physicalNode(1, 1, 0), scanNode(1, 11, 0), null);
        SubTask rk2 = new SubTask(2, "RK1-2", "RK1-2", 1, "RK1", "Rk1", 2,
                scanNode(1, 11, 0), physicalNode(1, 7, 0), null);
        rk2.setRellyOnSubTask(rk1);
        SubTask rk3 = new SubTask(3, "RK1-3", "RK1-3", 1, "RK1", "Rk1", 3,
                physicalNode(1, 7, 0), physicalNode(1000, 1000, 0), null);
        rk3.setRellyOnSubTask(rk2);
        subTaskList.add(rk1);
        subTaskList.add(rk2);
        subTaskList.add(rk3);
        SubTask rk4 = new SubTask(4, "RK2-1", "RK2-1", 2, "RK2", "Rk2", 1,
                physicalNode(1, 1, 0), scanNode(1, 11, 0), null);
        SubTask rk5 = new SubTask(5, "RK2-2", "RK2-2", 2, "RK2", "Rk2", 2,
                scanNode(1, 11, 0), physicalNode(1, 9, 0), null);
        rk5.setRellyOnSubTask(rk4);
        SubTask rk6 = new SubTask(6, "RK2-3", "RK2-3", 2, "RK2", "Rk2", 3,
                physicalNode(1, 9, 0), physicalNode(2000, 2000, 0), null);
        rk6.setRellyOnSubTask(rk5);
        subTaskList.add(rk4);
        subTaskList.add(rk5);
        subTaskList.add(rk6);
        TaskSolution taskSolution = new TaskSolution();
        taskSolution.setDeviceList(Lists.newArrayList(rgv, stacker1, stacker2));
        taskSolution.setSubTaskList(subTaskList);
        return taskSolution;
    }

    public static NodeDTO scanNode(int x, int y, int z) {
        NodeDTO scanNode = new NodeDTO();
        scanNode.setX(x);
        scanNode.setY(y);
        scanNode.setZ(z);
        scanNode.setNodeType(NodeTypeEnum.VIRTUAL.getCode());
        scanNode.setActionDTOSet(Set.of(new ActionDTO(3, 1, 1)));
        return scanNode;
    }

    public static NodeDTO physicalNode(int x, int y, int z) {
        NodeDTO physicalNode = new NodeDTO();
        physicalNode.setX(x);
        physicalNode.setY(y);
        physicalNode.setZ(z);
        physicalNode.setNodeType(NodeTypeEnum.PHYSICAL.getCode());
        physicalNode.setActionDTOSet(Set.of(new ActionDTO(ActionTypeEnum.GET.getCode(), 1, 1),
                new ActionDTO(ActionTypeEnum.PUT.getCode(), 2, 1)));
        return physicalNode;
    }

    public static void print(TaskSolution taskSolution) {
        List<Device> deviceList = taskSolution.getDeviceList();
        int maxTime = 0;
        System.out.printf("%-10s|", "|");
        for (Device device : deviceList) {
            maxTime = Math.max(maxTime, device.getEndTime());
            System.out.printf("%-20s|", device.getDeviceName());
        }
        System.out.println();
        for (int i = 0; i < maxTime; i++) {
            int start = i;
            int end = i + 1;
            System.out.printf("%-10s|", start + "-" + end);
            for (Device device : deviceList) {
                List<SubTask> taskList = device.getSubTaskList();
                if (taskList.isEmpty()) {
                    System.out.printf("%-20s|", "|");
                    continue;
                }
                SubTask in = null;
                for (SubTask subTask : taskList) {
                    if (subTask.getPlanStartTime() == null) {
                        continue;
                    }
                    if (subTask.getPlanStartTime() <= start && subTask.getPlanEndTime() >= end) {
                        in = subTask;
                        break;
                    }

                }
                if (in == null) {
                    System.out.printf("%-20s|", "-");
                } else {
                    System.out.printf("%-20s|", in.getSubTaskName());
                }
            }
            System.out.println();
        }


    }

}
