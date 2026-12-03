// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CreateErrorPagesRedirectRuleResponseBody extends TeaModel {
    /**
     * <p>The configuration ID.</p>
     * 
     * <strong>example:</strong>
     * <p>427428371703808</p>
     */
    @NameInMap("ConfigId")
    public Long configId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>D1D7BBB5-9B5B-5A29-8848-398F3CA18A8A</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateErrorPagesRedirectRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateErrorPagesRedirectRuleResponseBody self = new CreateErrorPagesRedirectRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateErrorPagesRedirectRuleResponseBody setConfigId(Long configId) {
        this.configId = configId;
        return this;
    }
    public Long getConfigId() {
        return this.configId;
    }

    public CreateErrorPagesRedirectRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
