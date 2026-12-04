// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class UpdateEvaluationRunResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>3FE4CD1E-FF41-56BE-B590-7A021D9C1524</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateEvaluationRunResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateEvaluationRunResponseBody self = new UpdateEvaluationRunResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateEvaluationRunResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
