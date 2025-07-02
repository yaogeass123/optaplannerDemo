package com.example.demo.opta.enums;

import lombok.Getter;

/**
 * 默认的动作类型枚举 物理节点必须要挂载这两种能力
 *
 * @author yaochenguang
 */
@Getter
public enum ActionTypeEnum {

    GET(1, "拿"),
    PUT(2, "放"),
    ;

    private final Integer code;

    private final String desc;

    ActionTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

}