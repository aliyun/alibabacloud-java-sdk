// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteEvaluationTaskResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>6F27C480-AB6E-4D02-9B51-8AD3675FC719</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DeleteEvaluationTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteEvaluationTaskResponseBody self = new DeleteEvaluationTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteEvaluationTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
