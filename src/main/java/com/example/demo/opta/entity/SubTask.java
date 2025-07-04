package com.example.demo.opta.entity;

import com.example.demo.opta.dto.NodeDTO;
import com.example.demo.opta.listener.StartTimeUpdatingVariableListener;
import com.example.demo.opta.persistence.JacksonUniqueIdGenerator;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.optaplanner.core.api.domain.entity.PlanningEntity;
import org.optaplanner.core.api.domain.variable.InverseRelationShadowVariable;
import org.optaplanner.core.api.domain.variable.ShadowVariable;

import java.time.LocalDateTime;

/**
 * 解决方案 任务
 *
 * @author yaochenguang
 */
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@PlanningEntity
@JsonIdentityInfo(generator = JacksonUniqueIdGenerator.class)
public class SubTask extends AbstractPersistable {

    private Integer subTaskId;

    private String subTaskName;

    private String subTaskCode;

    private Integer taskId;

    private String taskCode;

    private String taskName;

    private Integer sort;

    private NodeDTO sourceNode;

    private NodeDTO targetNode;

    private LocalDateTime createOn;

    /**
     * 依赖的任务
     */
    private SubTask rellyOnSubTask;

    @InverseRelationShadowVariable(sourceVariableName = "subTaskList")
    private Device device;

    @ShadowVariable(variableListenerClass = StartTimeUpdatingVariableListener.class,
            sourceEntityClass = Device.class, sourceVariableName = "subTaskList")
    private Integer planStartTime;

    private Integer planEndTime;


    public SubTask(Integer subTaskId, String subTaskName, String subTaskCode, Integer taskId, String taskCode,
                   String taskName, Integer sort, NodeDTO sourceNode, NodeDTO targetNode, LocalDateTime createOn) {
        super.id = Long.valueOf(subTaskId);
        this.subTaskId = subTaskId;
        this.subTaskName = subTaskName;
        this.subTaskCode = subTaskCode;
        this.taskId = taskId;
        this.taskCode = taskCode;
        this.taskName = taskName;
        this.sort = sort;
        this.sourceNode = sourceNode;
        this.targetNode = targetNode;
        this.createOn = createOn;
    }

}
