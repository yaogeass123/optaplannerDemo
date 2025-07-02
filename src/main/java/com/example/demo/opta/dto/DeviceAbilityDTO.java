package com.example.demo.opta.dto;

import lombok.Data;

/**
 * 设备能力信息
 *
 * @author yaochenguang
 */
@Data
public class DeviceAbilityDTO {

    /**
     * 设备ID
     */
    private Integer deviceId;

    /**
     * 时间消耗
     */
    private Integer timeCost;

    /**
     * 源节点
     */
    private NodeDTO sourceNode;

    /**
     * 目标节点
     */
    private NodeDTO targetNode;

}
