package com.example.demo.opta.constraints;

import com.example.demo.opta.dto.DeviceAbilityDTO;
import com.example.demo.opta.entity.Device;
import com.example.demo.opta.entity.SubTask;
import org.optaplanner.core.api.score.buildin.bendable.BendableScore;
import org.optaplanner.core.api.score.buildin.bendablelong.BendableLongScore;
import org.optaplanner.core.api.score.stream.Constraint;
import org.optaplanner.core.api.score.stream.ConstraintFactory;
import org.optaplanner.core.api.score.stream.ConstraintProvider;
import org.springframework.util.CollectionUtils;

import java.util.Objects;
import java.util.Set;

/**
 * 约束条件
 *
 * @author yaochenguang
 */
public class TaskConstraint implements ConstraintProvider {

    private static final int BENDABLE_SCORE_HARD_LEVELS_SIZE = 1;

    private static final int BENDABLE_SCORE_SOFT_LEVELS_SIZE = 4;


    @Override
    public Constraint[] defineConstraints(ConstraintFactory constraintFactory) {
        return new Constraint[]{
                abilityConstraint(constraintFactory),
                timeConstraint(constraintFactory),
                taskOrderConstraint(constraintFactory),
                deviceTaskConstraint(constraintFactory),
                taskConsecutiveConstraint(constraintFactory),
                minimizeMakespan(constraintFactory),
        };
    }

    private Constraint abilityConstraint(ConstraintFactory constraintFactory) {
        //任务选择的设备需要有对应能力
        return constraintFactory.forEach(SubTask.class)
                .filter(subTask -> {
                    if (subTask.getDevice() == null) {
                        return true;
                    }
                    Set<DeviceAbilityDTO> abilities = subTask.getDevice().getDeviceAbilitySet();
                    if (CollectionUtils.isEmpty(abilities)) {
                        return true;
                    }
                    for (DeviceAbilityDTO ability : abilities) {
                        if (ability.getSourceNode().equals(subTask.getSourceNode()) &&
                                ability.getTargetNode().equals(subTask.getTargetNode())) {
                            return false;
                        }
                    }
                    return true;
                })
                .penalize(BendableLongScore.ofHard(BENDABLE_SCORE_HARD_LEVELS_SIZE, BENDABLE_SCORE_SOFT_LEVELS_SIZE, 0, 10))
                .asConstraint("abilityConstraint");
    }

    private Constraint timeConstraint(ConstraintFactory constraintFactory) {
        //同一个设备的子任务时间上不能有冲突
        return constraintFactory.forEachUniquePair(SubTask.class)
                .filter((o1, o2) -> o1.getDevice() != null && o2.getDevice() != null)
                .filter((o1, o2) -> o1.getDevice().getDeviceId().equals(o2.getDevice().getDeviceId()))
                .filter((o1, o2) -> o1.getPlanEndTime() > o2.getPlanStartTime() && o1.getPlanStartTime() < o2.getPlanEndTime())
                .penalize(BendableLongScore.ofHard(BENDABLE_SCORE_HARD_LEVELS_SIZE, BENDABLE_SCORE_SOFT_LEVELS_SIZE, 0, 2))
                .asConstraint("timeConstraint");
    }

    private Constraint taskOrderConstraint(ConstraintFactory constraintFactory) {
        //同一个设备子任务间保证有序
        return constraintFactory.forEachUniquePair(SubTask.class)
                .filter((o1, o2) -> o1.getDevice() != null && o2.getDevice() != null)
                .filter((o1, o2) -> o1.getTaskCode().equals(o2.getTaskCode()))
                .filter((o1, o2) -> o1.getSort() < o2.getSort() && o1.getPlanStartTime() > o2.getPlanStartTime())
                .penalize(BendableLongScore.ofHard(BENDABLE_SCORE_HARD_LEVELS_SIZE, BENDABLE_SCORE_SOFT_LEVELS_SIZE, 0, 2))
                .asConstraint("taskOrderConstraint");
    }

    private Constraint minimizeMakespan(ConstraintFactory constraintFactory) {
        //总时长最小
        return constraintFactory.forEach(Device.class)
                .penalizeLong(BendableLongScore.ofSoft(BENDABLE_SCORE_HARD_LEVELS_SIZE, BENDABLE_SCORE_SOFT_LEVELS_SIZE, 1, 1),
                        device -> (long) device.getEndTime() * device.getEndTime())
                .asConstraint("Minimize makespan, latest ending employee first");
    }

    private Constraint deviceTaskConstraint(ConstraintFactory constraintFactory) {
        //同一个父任务只能由一台设备运行
        return constraintFactory.forEachUniquePair(SubTask.class)
                .filter((o1, o2) -> o1.getDevice() != null && o2.getDevice() != null)
                .filter((o1, o2) -> o1.getTaskCode().equals(o2.getTaskCode()))
                .filter((o1, o2) -> !o1.getDevice().getDeviceId().equals(o2.getDevice().getDeviceId()))
                .penalize(BendableLongScore.ofHard(BENDABLE_SCORE_HARD_LEVELS_SIZE, BENDABLE_SCORE_SOFT_LEVELS_SIZE, 0, 1))
                .asConstraint("deviceTaskConstraint");
    }

    private Constraint taskConsecutiveConstraint(ConstraintFactory constraintFactory) {
        //同一个父任务只能由一台设备运行
        return constraintFactory.forEachUniquePair(SubTask.class)
                .filter((o1, o2) -> o1.getTaskCode().equals(o2.getTaskCode()))
                .filter((o1, o2) -> o1.getSort() == o2.getSort() + 1)
                .filter((o1, o2) -> !Objects.equals(o1.getPlanEndTime(), o2.getPlanStartTime()))
                .penalize(BendableLongScore.ofHard(BENDABLE_SCORE_HARD_LEVELS_SIZE, BENDABLE_SCORE_SOFT_LEVELS_SIZE, 0, 1))
                .asConstraint("taskConsecutiveConstraint");
    }

}
