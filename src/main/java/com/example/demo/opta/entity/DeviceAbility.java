package com.example.demo.opta.entity;

import lombok.Data;

@Data
public class DeviceAbility {

    private Integer deviceId;

    private String deviceCode;

    /**
     * 设备能力 0：移动 1：抓取 2:放置 3：扫码 4：3D扫描
     */
    private Integer action;

    /**
     * 单位 分钟
     */
    private Integer timeCost;

    private Node from;

    private Node to;

}
