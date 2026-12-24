// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class Tag extends TeaModel {
    /**
     * <p>The tag key.</p>
     * 
     * <strong>example:</strong>
     * <p>test-key</p>
     */
    @NameInMap("key")
    public String key;

    /**
     * <p>The tag value.</p>
     * 
     * <strong>example:</strong>
     * <p>test-value</p>
     */
    @NameInMap("value")
    public String value;

    public static Tag build(java.util.Map<String, ?> map) throws Exception {
        Tag self = new Tag();
        return TeaModel.build(map, self);
    }

    public Tag setKey(String key) {
        this.key = key;
        return this;
    }
    public String getKey() {
        return this.key;
    }

    public Tag setValue(String value) {
        this.value = value;
        return this;
    }
    public String getValue() {
        return this.value;
    }

}
