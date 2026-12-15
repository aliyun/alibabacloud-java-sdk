// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class CreateArchiveRuleResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>330471C2-F8D7-5EAA-9AED-AC3D79C209AC</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateArchiveRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateArchiveRuleResponseBody self = new CreateArchiveRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateArchiveRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
