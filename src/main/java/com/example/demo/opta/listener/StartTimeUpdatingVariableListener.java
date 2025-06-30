package com.example.demo.opta.listener;

import com.example.demo.opta.entity.Device;
import com.example.demo.opta.entity.DeviceAbility;
import com.example.demo.opta.entity.SubTask;
import com.example.demo.opta.solution.TaskSolution;
import org.optaplanner.core.api.domain.variable.ListVariableListener;
import org.optaplanner.core.api.score.director.ScoreDirector;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class StartTimeUpdatingVariableListener implements ListVariableListener<TaskSolution, Device, SubTask> {

    @Override
    public void afterListVariableElementUnassigned(ScoreDirector<TaskSolution> scoreDirector, SubTask subTask) {
        scoreDirector.beforeVariableChanged(subTask, "planStartTime");
        subTask.setPlanStartTime(null);
        scoreDirector.afterVariableChanged(subTask, "planStartTime");
    }

    @Override
    public void beforeListVariableChanged(ScoreDirector<TaskSolution> scoreDirector, Device device, int fromIndex, int toIndex) {
        //
    }

    @Override
    public void afterListVariableChanged(ScoreDirector<TaskSolution> scoreDirector, Device device, int fromIndex, int toIndex) {
        updateStartTime(scoreDirector, device, fromIndex);
    }

    @Override
    public void beforeEntityAdded(ScoreDirector<TaskSolution> scoreDirector, Device device) {
        throw new UnsupportedOperationException("This example does not support adding employees.");
    }

    @Override
    public void afterEntityAdded(ScoreDirector<TaskSolution> scoreDirector, Device device) {
        throw new UnsupportedOperationException("This example does not support adding employees.");
    }

    @Override
    public void beforeEntityRemoved(ScoreDirector<TaskSolution> scoreDirector, Device device) {
        throw new UnsupportedOperationException("This example does not support adding employees.");
    }

    @Override
    public void afterEntityRemoved(ScoreDirector<TaskSolution> scoreDirector, Device device) {
        throw new UnsupportedOperationException("This example does not support adding employees.");
    }

    protected void updateStartTime(ScoreDirector<TaskSolution> scoreDirector, Device device, int index) {
        List<SubTask> tasks = device.getSubTaskList();
        Integer previousEndTime = index == 0 ? Integer.valueOf(0) : tasks.get(index - 1).getPlanEndTime();
        Map<Integer, Integer> abilityTimeCostMap = device.getDeviceAbilitySet().stream().collect(Collectors.toMap(DeviceAbility::getAction, DeviceAbility::getTimeCost));
        for (int i = index; i < tasks.size(); i++) {
            SubTask t = tasks.get(i);
            Integer startTime = previousEndTime;
            if (!Objects.equals(t.getPlanStartTime(), startTime)) {
                scoreDirector.beforeVariableChanged(t, "planStartTime");
                t.setPlanStartTime(startTime);
                //todo ，临时随意设置
                t.setPlanEndTime(startTime + abilityTimeCostMap.getOrDefault(t.getAction(), 2));
                scoreDirector.afterVariableChanged(t, "planStartTime");
            }
            previousEndTime = t.getPlanEndTime();
        }
    }

//    private Integer calculateStartTime(SubTask task, Integer previousEndTime) {
//        if (previousEndTime == null) {
//            return null;
//        }
//        return Math.max(task.getPlanStartTime() + 2, previousEndTime);
//    }
}
