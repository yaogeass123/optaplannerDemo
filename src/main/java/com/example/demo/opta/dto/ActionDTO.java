package com.example.demo.opta.dto;

import lombok.Data;

/**
 * 动作信息
 *
 * @author yaochenguang
 */
@Data
public class ActionDTO {

    /**
     * 动作类型
     */
    private Integer actionType;

    /**
     * 动作顺序
     */
    private Integer sort;

    /**
     * 动作时间
     */
    private Integer timeCost;

}
