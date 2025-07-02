package com.example.demo.opta.entity;

import com.example.demo.opta.dto.DeviceAbilityDTO;
import com.example.demo.opta.persistence.JacksonUniqueIdGenerator;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.google.common.collect.Lists;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.optaplanner.core.api.domain.entity.PlanningEntity;
import org.optaplanner.core.api.domain.variable.PlanningListVariable;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Set;

/**
 * 解决方案 设备
 *
 * @author yaochenguang
 */
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@PlanningEntity
@JsonIdentityInfo(generator = JacksonUniqueIdGenerator.class)
public class Device extends AbstractPersistable {

    private Integer deviceId;

    private String deviceCode;

    private String deviceName;

    @PlanningListVariable
    private List<SubTask> subTaskList;

    private Set<DeviceAbilityDTO> deviceAbilitySet;

    public Device(Integer deviceId, String deviceCode, String deviceName, Set<DeviceAbilityDTO> deviceAbilitySet) {
        super.id = Long.valueOf(deviceId);
        this.deviceId = deviceId;
        this.deviceCode = deviceCode;
        this.deviceName = deviceName;
        this.subTaskList = Lists.newArrayList();
        this.deviceAbilitySet = deviceAbilitySet;
    }


    @JsonIgnore
    public Integer getEndTime() {
        return CollectionUtils.isEmpty(subTaskList) ? 0 : subTaskList.get(subTaskList.size() - 1).getPlanEndTime();
    }

}
