package com.example.demo.opta.listener;

import com.example.demo.opta.constants.DefaultConstant;
import com.example.demo.opta.dto.ActionDTO;
import com.example.demo.opta.dto.DeviceAbilityDTO;
import com.example.demo.opta.entity.Device;
import com.example.demo.opta.entity.SubTask;
import com.example.demo.opta.enums.ActionTypeEnum;
import com.example.demo.opta.enums.NodeTypeEnum;
import com.example.demo.opta.solution.TaskSolution;
import org.optaplanner.core.api.domain.variable.ListVariableListener;
import org.optaplanner.core.api.score.director.ScoreDirector;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * 更新开始时间
 *
 * @author yaochengaung
 */
public class StartTimeUpdatingVariableListener implements ListVariableListener<TaskSolution, Device, SubTask> {

    @Override
    public void afterListVariableElementUnassigned(ScoreDirector<TaskSolution> scoreDirector, SubTask subTask) {
        scoreDirector.beforeVariableChanged(subTask, "planStartTime");
        subTask.setPlanStartTime(null);
        subTask.setPlanEndTime(null);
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
        Set<DeviceAbilityDTO> abilities = device.getDeviceAbilitySet();
        for (int i = index; i < tasks.size(); i++) {
            SubTask t = tasks.get(i);
            Integer startTime = t.getRellyOnSubTask() == null || t.getRellyOnSubTask().getPlanEndTime() == null ?
                    previousEndTime : Math.max(previousEndTime, t.getRellyOnSubTask().getPlanEndTime());
            if (!Objects.equals(t.getPlanStartTime(), startTime)) {
                scoreDirector.beforeVariableChanged(t, "planStartTime");
                t.setPlanStartTime(startTime);
                t.setPlanEndTime(calculateStartTime(startTime, t, abilities));
                scoreDirector.afterVariableChanged(t, "planStartTime");
            }
            previousEndTime = t.getPlanEndTime();
        }
    }

    private Integer calculateStartTime(Integer startTime, SubTask task, Set<DeviceAbilityDTO> abilities) {
        if (startTime == null) {
            return null;
        }
        DeviceAbilityDTO ability = abilities.stream()
                .filter(o -> task.getSourceNode().equals(o.getSourceNode()) && task.getTargetNode().equals(o.getTargetNode()))
                .findFirst().orElse(null);
        //没有对应能力设置一个很大的值
        Integer endTime = startTime + (ability == null ? DefaultConstant.BIG_VALUE : ability.getTimeCost());
        if (NodeTypeEnum.PHYSICAL.getCode().equals(task.getSourceNode().getNodeType())) {
            Set<ActionDTO> actions = task.getSourceNode().getActionDTOSet();
            if (!CollectionUtils.isEmpty(actions)) {
                ActionDTO get = actions.stream()
                        .filter(o -> ActionTypeEnum.GET.getCode().equals(o.getActionType()))
                        .findFirst().orElse(null);
                endTime += get == null ? DefaultConstant.BIG_VALUE : get.getTimeCost();
            } else {
                //没有动作设置一个很大的值
                endTime += DefaultConstant.BIG_VALUE;
            }
        }
        if (NodeTypeEnum.PHYSICAL.getCode().equals(task.getTargetNode().getNodeType())) {
            Set<ActionDTO> actions = task.getTargetNode().getActionDTOSet();
            if (!CollectionUtils.isEmpty(actions)) {
                ActionDTO put = actions.stream()
                        .filter(o -> ActionTypeEnum.PUT.getCode().equals(o.getActionType()))
                        .findFirst().orElse(null);
                endTime += put == null ? DefaultConstant.BIG_VALUE : put.getTimeCost();
            } else {
                //没有动作设置一个很大的值
                endTime += DefaultConstant.BIG_VALUE;
            }
        } else {
            //虚拟节点的动作在target的时候进行 并加入时间消耗
            Set<ActionDTO> actions = task.getTargetNode().getActionDTOSet();
            if (!CollectionUtils.isEmpty(actions)) {
                for (ActionDTO action : actions) {
                    endTime += action.getTimeCost();
                }
            }
        }
        return endTime;
    }
}
