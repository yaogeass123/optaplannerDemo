package com.example.demo.opta.dto;

import lombok.Data;

import java.util.Set;

/**
 * 设备信息
 *
 * @author yaochenguang
 */
@Data
public class DeviceDTO {

    /**
     * 设备id
     */
    private Integer deviceId;

    /**
     * 设备编号
     */
    private String deviceCode;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 设备能力
     */
    private Set<DeviceAbilityDTO> deviceAbilitySet;

}
