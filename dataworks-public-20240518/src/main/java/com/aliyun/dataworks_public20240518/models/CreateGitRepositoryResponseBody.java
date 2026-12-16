// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateGitRepositoryResponseBody extends TeaModel {
    /**
     * <p>The ID of the newly created resource.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateGitRepositoryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateGitRepositoryResponseBody self = new CreateGitRepositoryResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateGitRepositoryResponseBody setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public CreateGitRepositoryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
