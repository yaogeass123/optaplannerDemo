package com.example.demo.opta.dto;

import lombok.Data;

import java.util.Objects;
import java.util.Set;

/**
 * 节点信息
 *
 * @author yaochenguang
 */
@Data
public class NodeDTO {

    /**
     * x坐标
     */
    private Integer x;

    /**
     * y坐标
     */
    private Integer y;

    /**
     * z坐标
     */
    private Integer z;

    /**
     * 节点类型 1：物理节点 2：虚拟节点
     * 物理节点：真实存在的节点，作为源节点要获取获取的动作，作为目标节点要获取放置的动作
     * 虚拟节点：流程中定义的节点，不需要取和放的动作，但可能有额外的动作要执行比如扫描或者3D扫描
     */
    private Integer nodeType;

    /**
     * 挂载的动作信息
     */
    private Set<ActionDTO> actionDTOSet;

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        NodeDTO nodeDTO = (NodeDTO) o;
        return Objects.equals(x, nodeDTO.x) &&
                Objects.equals(y, nodeDTO.y) &&
                Objects.equals(z, nodeDTO.z) &&
                Objects.equals(nodeType, nodeDTO.nodeType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y, z);
    }


}
