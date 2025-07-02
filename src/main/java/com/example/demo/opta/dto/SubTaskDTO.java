package com.example.demo.opta.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 待排程的子任务信息
 *
 * @author yaochenguang
 */
@Data
public class SubTaskDTO {

    /**
     * 子任务ID
     */
    private Integer subTaskId;

    /**
     * 子任务名称
     */
    private String subTaskName;

    /**
     * 子任务编码
     */
    private String subTaskCode;

    /**
     * 任务ID
     */
    private Integer taskId;

    /**
     * 任务编码
     */
    private String taskCode;

    /**
     * 任务名称
     */
    private String taskName;

    /**
     * 子任务顺序
     */
    private Integer sort;

    /**
     * 源节点
     */
    private NodeDTO sourceNode;

    /**
     * 目标节点
     */
    private NodeDTO targetNode;

    /**
     * 设备ID
     */
    private Integer deviceId;

    /**
     * 计划开始时间
     */
    private Integer planStartTime;

    /**
     * 计划结束时间
     */
    private Integer planEndTime;

    /**
     * 创建时间
     */
    private LocalDateTime createOn;

}
