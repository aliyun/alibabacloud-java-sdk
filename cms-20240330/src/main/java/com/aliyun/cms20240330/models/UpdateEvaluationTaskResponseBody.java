// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateEvaluationTaskResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>12A345B6-7890-412C-A123-45D678EF9A0B</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateEvaluationTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateEvaluationTaskResponseBody self = new UpdateEvaluationTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateEvaluationTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
