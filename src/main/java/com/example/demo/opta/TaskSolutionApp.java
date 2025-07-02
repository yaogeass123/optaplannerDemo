package com.example.demo.opta;

import com.example.demo.opta.constraints.TaskConstraint;
import com.example.demo.opta.entity.Device;
import com.example.demo.opta.entity.SubTask;
import com.example.demo.opta.solution.TaskSolution;
import com.google.common.collect.Lists;
import org.optaplanner.core.api.solver.Solver;
import org.optaplanner.core.api.solver.SolverFactory;
import org.optaplanner.core.config.solver.SolverConfig;

import java.time.Duration;
import java.util.List;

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
                .withTerminationSpentLimit(Duration.ofSeconds(5)));

        // Load the problem
        TaskSolution problem = generateDemoData();
        Solver<TaskSolution> solver = solverFactory.buildSolver();
        TaskSolution solution = solver.solve(problem);
        print(solution);
    }

    private static TaskSolution generateDemoData() {
//        Device rgv = new Device(1, "RGV001", "RGV001", rgvAbility(1, "RGV001"));
//        Device rgv2 = new Device(2, "RGV002", "RGV002", rgvAbility(2, "RGV002"));

//        Device stack = new Device();
//        stack.setDeviceId(1);
//        stack.setDeviceCode("STACK001");
//        stack.setDeviceName("STACK001");
//        stack.setDeviceAbilitySet(stackAbility(stack.getDeviceId(), stack.getDeviceCode()));

        //生成n拆解任务
        List<SubTask> subTaskList = Lists.newArrayList();
//        for (int i = 0; i < 2; i++) {
//            String taskCode = "TASK" + i;
//            //拿
//            subTaskList.add(generateSubTask(i, taskCode, 1, 1));
//            //运
//            subTaskList.add(generateSubTask(i, taskCode, 2, 0));
//            //扫
//            subTaskList.add(generateSubTask(i, taskCode, 3, 4));
//            //运
//            subTaskList.add(generateSubTask(i, taskCode, 4, 0));
//            //放
//            subTaskList.add(generateSubTask(i, taskCode, 5, 2));
//        }
//        Collections.shuffle(subTaskList);
        TaskSolution taskSolution = new TaskSolution();
//        taskSolution.setDeviceList(Lists.newArrayList(rgv, rgv2));
//        taskSolution.setSubTaskList(subTaskList);
        return taskSolution;
    }

//    private static SubTask generateSubTask(Integer taskId, String taskCode, Integer p, Integer action) {
//        return new SubTask(taskId * 10 + p, taskCode + "-" + p, taskCode + "-" + p,
//                taskId, taskCode, taskCode, action, p, "Material" + taskId);
//    }
//
//    private static Set<DeviceAbility> rgvAbility(Integer deviceId, String deviceCode) {
//        Set<DeviceAbility> abilitySet = new HashSet<>();
//        abilitySet.add(move(deviceId, deviceCode, 2));
//        abilitySet.add(get(deviceId, deviceCode, 1));
//        abilitySet.add(put(deviceId, deviceCode, 1));
//        abilitySet.add(scan(deviceId, deviceCode, 1));
//        return abilitySet;
//    }
//
//    private static Set<DeviceAbility> stackAbility(Integer deviceId, String deviceCode) {
//        Set<DeviceAbility> abilitySet = new HashSet<>();
//        abilitySet.add(move(deviceId, deviceCode, 2));
//        abilitySet.add(get(deviceId, deviceCode, 1));
//        abilitySet.add(put(deviceId, deviceCode, 1));
//        return abilitySet;
//    }
//
//    private static DeviceAbility move(Integer deviceId, String deviceCode, Integer timeCost) {
//        DeviceAbility ability = new DeviceAbility();
//        ability.setAction(0);
//        ability.setDeviceId(deviceId);
//        ability.setDeviceCode(deviceCode);
//        ability.setTimeCost(timeCost);
//        return ability;
//    }
//
//    private static DeviceAbility get(Integer deviceId, String deviceCode, Integer timeCost) {
//        DeviceAbility ability = new DeviceAbility();
//        ability.setAction(1);
//        ability.setDeviceId(deviceId);
//        ability.setDeviceCode(deviceCode);
//        ability.setTimeCost(timeCost);
//        return ability;
//    }
//
//
//    private static DeviceAbility put(Integer deviceId, String deviceCode, Integer timeCost) {
//        DeviceAbility ability = new DeviceAbility();
//        ability.setAction(2);
//        ability.setDeviceId(deviceId);
//        ability.setDeviceCode(deviceCode);
//        ability.setTimeCost(timeCost);
//        return ability;
//    }
//
//    private static DeviceAbility locate(Integer deviceId, String deviceCode, Integer timeCost) {
//        DeviceAbility ability = new DeviceAbility();
//        ability.setAction(3);
//        ability.setDeviceId(deviceId);
//        ability.setDeviceCode(deviceCode);
//        ability.setTimeCost(timeCost);
//        return ability;
//    }
//
//    private static DeviceAbility scan(Integer deviceId, String deviceCode, Integer timeCost) {
//        DeviceAbility ability = new DeviceAbility();
//        ability.setAction(4);
//        ability.setDeviceId(deviceId);
//        ability.setDeviceCode(deviceCode);
//        ability.setTimeCost(timeCost);
//        return ability;
//    }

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
