// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class Toleration extends TeaModel {
    /**
     * <p>The node taint effect to tolerate. For example, NoSchedule indicates that new pods that do not tolerate this taint are not scheduled to the node.</p>
     * 
     * <strong>example:</strong>
     * <p>NoSchedule</p>
     */
    @NameInMap("Effect")
    public String effect;

    /**
     * <p>The key that matches the node taint.</p>
     * 
     * <strong>example:</strong>
     * <p>dedicated</p>
     */
    @NameInMap("Key")
    public String key;

    /**
     * <p>The matching method for the key and value. For example, Equal indicates matching by key and value.</p>
     * 
     * <strong>example:</strong>
     * <p>Equal</p>
     */
    @NameInMap("Operator")
    public String operator;

    /**
     * <p>The value that matches the node taint.</p>
     * 
     * <strong>example:</strong>
     * <p>stateful</p>
     */
    @NameInMap("Value")
    public String value;

    public static Toleration build(java.util.Map<String, ?> map) throws Exception {
        Toleration self = new Toleration();
        return TeaModel.build(map, self);
    }

    public Toleration setEffect(String effect) {
        this.effect = effect;
        return this;
    }
    public String getEffect() {
        return this.effect;
    }

    public Toleration setKey(String key) {
        this.key = key;
        return this;
    }
    public String getKey() {
        return this.key;
    }

    public Toleration setOperator(String operator) {
        this.operator = operator;
        return this;
    }
    public String getOperator() {
        return this.operator;
    }

    public Toleration setValue(String value) {
        this.value = value;
        return this;
    }
    public String getValue() {
        return this.value;
    }

}
