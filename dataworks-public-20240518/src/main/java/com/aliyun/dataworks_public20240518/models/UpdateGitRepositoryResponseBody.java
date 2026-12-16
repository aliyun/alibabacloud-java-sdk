// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class UpdateGitRepositoryResponseBody extends TeaModel {
    /**
     * <p>The request identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateGitRepositoryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateGitRepositoryResponseBody self = new UpdateGitRepositoryResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateGitRepositoryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
