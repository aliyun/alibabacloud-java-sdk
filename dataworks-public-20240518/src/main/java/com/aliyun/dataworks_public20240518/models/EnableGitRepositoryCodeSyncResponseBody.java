// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class EnableGitRepositoryCodeSyncResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static EnableGitRepositoryCodeSyncResponseBody build(java.util.Map<String, ?> map) throws Exception {
        EnableGitRepositoryCodeSyncResponseBody self = new EnableGitRepositoryCodeSyncResponseBody();
        return TeaModel.build(map, self);
    }

    public EnableGitRepositoryCodeSyncResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
