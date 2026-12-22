// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class InstanceCategory extends TeaModel {
    /**
     * <p>The default value.</p>
     * 
     * <strong>example:</strong>
     * <p>CLUSTER</p>
     */
    @NameInMap("DefaultValue")
    public String defaultValue;

    /**
     * <p>The list of applicable instance families.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;BIG_DATA&quot;]</p>
     */
    @NameInMap("Keys")
    public java.util.List<String> keys;

    /**
     * <p>The list of deployment set strategies available for these instance families.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;CLUSTER&quot;]</p>
     */
    @NameInMap("Values")
    public java.util.List<String> values;

    public static InstanceCategory build(java.util.Map<String, ?> map) throws Exception {
        InstanceCategory self = new InstanceCategory();
        return TeaModel.build(map, self);
    }

    public InstanceCategory setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }
    public String getDefaultValue() {
        return this.defaultValue;
    }

    public InstanceCategory setKeys(java.util.List<String> keys) {
        this.keys = keys;
        return this;
    }
    public java.util.List<String> getKeys() {
        return this.keys;
    }

    public InstanceCategory setValues(java.util.List<String> values) {
        this.values = values;
        return this;
    }
    public java.util.List<String> getValues() {
        return this.values;
    }

}
