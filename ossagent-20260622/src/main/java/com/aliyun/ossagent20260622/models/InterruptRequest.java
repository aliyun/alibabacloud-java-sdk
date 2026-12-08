// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ossagent20260622.models;

import com.aliyun.tea.*;

public class InterruptRequest extends TeaModel {
    /**
     * <p>The name of the dedicated environment for the agent.</p>
     * 
     * <strong>example:</strong>
     * <p>poc</p>
     */
    @NameInMap("env")
    public String env;

    public static InterruptRequest build(java.util.Map<String, ?> map) throws Exception {
        InterruptRequest self = new InterruptRequest();
        return TeaModel.build(map, self);
    }

    public InterruptRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

}
