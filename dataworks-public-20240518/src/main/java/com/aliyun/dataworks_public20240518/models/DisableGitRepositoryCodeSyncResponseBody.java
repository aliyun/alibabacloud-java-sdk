// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class DisableGitRepositoryCodeSyncResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DisableGitRepositoryCodeSyncResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DisableGitRepositoryCodeSyncResponseBody self = new DisableGitRepositoryCodeSyncResponseBody();
        return TeaModel.build(map, self);
    }

    public DisableGitRepositoryCodeSyncResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
