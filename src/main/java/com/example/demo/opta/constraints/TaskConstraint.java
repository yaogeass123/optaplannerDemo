package com.example.demo.opta.constraints;

import com.example.demo.opta.entity.DeviceAbility;
import com.example.demo.opta.entity.SubTask;
import org.optaplanner.core.api.score.buildin.bendable.BendableScore;
import org.optaplanner.core.api.score.stream.Constraint;
import org.optaplanner.core.api.score.stream.ConstraintFactory;
import org.optaplanner.core.api.score.stream.ConstraintProvider;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Set;

public class TaskConstraint implements ConstraintProvider {

    private static final int BENDABLE_SCORE_HARD_LEVELS_SIZE = 1;
    private static final int BENDABLE_SCORE_SOFT_LEVELS_SIZE = 4;


    @Override
    public Constraint[] defineConstraints(ConstraintFactory constraintFactory) {
        return new Constraint[]{
                abilityConstraint(constraintFactory),
                timeConstraint(constraintFactory),
                taskOrderConstraint(constraintFactory)
        };
    }

    private Constraint abilityConstraint(ConstraintFactory constraintFactory) {
        return constraintFactory.forEach(SubTask.class)
                .filter(subTask -> {
                    if (subTask.getDevice() == null) {
                        return true;
                    }
                    Set<DeviceAbility> abilities = subTask.getDevice().getDeviceAbilitySet();
                    if (CollectionUtils.isEmpty(abilities)) {
                        return true;
                    }
                    List<Integer> actionList = abilities.stream().map(DeviceAbility::getAction).toList();
                    return !actionList.contains(subTask.getAction());
                })
                .penalize(BendableScore.ofHard(BENDABLE_SCORE_HARD_LEVELS_SIZE, BENDABLE_SCORE_SOFT_LEVELS_SIZE, 0, 1))
                .asConstraint("abilityConstraint");
    }

    private Constraint timeConstraint(ConstraintFactory constraintFactory) {
        return constraintFactory.forEachUniquePair(SubTask.class)
                .filter((o1, o2) -> o1.getDevice() != null && o2.getDevice() != null)
                .filter((o1, o2) -> o1.getDevice().getDeviceId().equals(o2.getDevice().getDeviceId()))
                .filter((o1, o2) -> o1.getPlanEndTime() >= o2.getPlanStartTime() && o1.getPlanStartTime() <= o2.getPlanEndTime())
                .penalize(BendableScore.ofHard(BENDABLE_SCORE_HARD_LEVELS_SIZE, BENDABLE_SCORE_SOFT_LEVELS_SIZE, 0, 2))
                .asConstraint("timeConstraint");
    }

    private Constraint taskOrderConstraint(ConstraintFactory constraintFactory) {
        return constraintFactory.forEachUniquePair(SubTask.class)
                .filter((o1, o2) -> o1.getDevice() != null && o2.getDevice() != null)
                .filter((o1, o2) -> o1.getTaskCode().equals(o2.getTaskCode()))
                .filter((o1, o2) -> o1.getSort() < o2.getSort() && o1.getPlanStartTime() >= o2.getPlanEndTime())
                .penalize(BendableScore.ofHard(BENDABLE_SCORE_HARD_LEVELS_SIZE, BENDABLE_SCORE_SOFT_LEVELS_SIZE, 0, 1))
                .asConstraint("taskOrderConstraint");
    }


}
