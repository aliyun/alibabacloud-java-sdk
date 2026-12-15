// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class DeleteAnalyzerResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>D1936189-2F04-56BE-868F-C06A0417E9EB</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DeleteAnalyzerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteAnalyzerResponseBody self = new DeleteAnalyzerResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteAnalyzerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
