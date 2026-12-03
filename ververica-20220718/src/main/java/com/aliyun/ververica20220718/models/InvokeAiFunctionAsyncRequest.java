// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class InvokeAiFunctionAsyncRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("functionVersion")
    public String functionVersion;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("inputs")
    public java.util.Map<String, String> inputs;

    public static InvokeAiFunctionAsyncRequest build(java.util.Map<String, ?> map) throws Exception {
        InvokeAiFunctionAsyncRequest self = new InvokeAiFunctionAsyncRequest();
        return TeaModel.build(map, self);
    }

    public InvokeAiFunctionAsyncRequest setFunctionVersion(String functionVersion) {
        this.functionVersion = functionVersion;
        return this;
    }
    public String getFunctionVersion() {
        return this.functionVersion;
    }

    public InvokeAiFunctionAsyncRequest setInputs(java.util.Map<String, String> inputs) {
        this.inputs = inputs;
        return this;
    }
    public java.util.Map<String, String> getInputs() {
        return this.inputs;
    }

}
