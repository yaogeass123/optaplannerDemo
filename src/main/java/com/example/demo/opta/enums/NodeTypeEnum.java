package com.example.demo.opta.enums;

import lombok.Getter;

/**
 * 节点类型
 *
 * @author yaochenguang
 */
@Getter
public enum NodeTypeEnum {

    PHYSICAL(1, "物理节点"),
    VIRTUAL(2, "虚拟节点"),
    ;

    private final Integer code;

    private final String desc;

    NodeTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

}
