package com.example.demo.opta.solution;

import com.example.demo.opta.entity.AbstractPersistable;
import com.example.demo.opta.entity.Device;
import com.example.demo.opta.entity.SubTask;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.optaplanner.core.api.domain.solution.PlanningEntityCollectionProperty;
import org.optaplanner.core.api.domain.solution.PlanningScore;
import org.optaplanner.core.api.domain.solution.PlanningSolution;
import org.optaplanner.core.api.domain.solution.ProblemFactCollectionProperty;
import org.optaplanner.core.api.domain.valuerange.ValueRangeProvider;
import org.optaplanner.core.api.score.buildin.bendablelong.BendableLongScore;

import java.util.List;

/**
 * 解决方案
 *
 * @author yaochenguang
 */
@Data
@PlanningSolution
@EqualsAndHashCode(callSuper = true)
public class TaskSolution extends AbstractPersistable {

    /**
     * 子任务
     */
    @ValueRangeProvider
    @ProblemFactCollectionProperty
    private List<SubTask> subTaskList;

    /**
     * 设备
     */
    @PlanningEntityCollectionProperty
    private List<Device> deviceList;

    /**
     * 最终得分
     */
    @PlanningScore(bendableHardLevelsSize = 1, bendableSoftLevelsSize = 4)
    private BendableLongScore score;


}
