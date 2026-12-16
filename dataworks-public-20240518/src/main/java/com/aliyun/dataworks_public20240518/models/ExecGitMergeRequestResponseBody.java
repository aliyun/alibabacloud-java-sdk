// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ExecGitMergeRequestResponseBody extends TeaModel {
    /**
     * <p>The request identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ExecGitMergeRequestResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ExecGitMergeRequestResponseBody self = new ExecGitMergeRequestResponseBody();
        return TeaModel.build(map, self);
    }

    public ExecGitMergeRequestResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
