// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class InvokeAiFunctionAsyncHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static InvokeAiFunctionAsyncHeaders build(java.util.Map<String, ?> map) throws Exception {
        InvokeAiFunctionAsyncHeaders self = new InvokeAiFunctionAsyncHeaders();
        return TeaModel.build(map, self);
    }

    public InvokeAiFunctionAsyncHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public InvokeAiFunctionAsyncHeaders setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
