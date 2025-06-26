package com.example.demo.opta.entity;

import lombok.Data;

@Data
public class Node {

    private Integer x;

    private Integer y;

    private Integer z;

    /**
     * 节点类型 1：开始节点 2：虚拟节点 3：结束节点
     */
    private Integer type;

}
