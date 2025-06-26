package com.example.demo.opta.entity;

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

    /**
     * 任务动作 0：移动 1：抓取 2:放置 3：扫码 4：3D扫描
     */
    private Integer action;

    private Integer sort;

    private Node start;

    private Node end;

    private String materialCode;

    @InverseRelationShadowVariable(sourceVariableName = "subTaskList")
    private Device device;

    @ShadowVariable(variableListenerClass = StartTimeUpdatingVariableListener.class,
            sourceEntityClass = Device.class, sourceVariableName = "subTaskList")
    private Integer planStartTime;

    private Integer planEndTime;


    public SubTask(Integer subTaskId, String subTaskName, String subTaskCode, Integer taskId, String taskCode,
                   String taskName, Integer action, Integer sort, String materialCode) {
        super.id = Long.valueOf(subTaskId);
        this.subTaskId = subTaskId;
        this.subTaskName = subTaskName;
        this.subTaskCode = subTaskCode;
        this.taskId = taskId;
        this.taskCode = taskCode;
        this.taskName = taskName;
        this.action = action;
        this.sort = sort;
        this.materialCode = materialCode;
    }

}
