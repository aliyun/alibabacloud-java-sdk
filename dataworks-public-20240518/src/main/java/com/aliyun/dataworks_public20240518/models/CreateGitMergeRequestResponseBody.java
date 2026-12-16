// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateGitMergeRequestResponseBody extends TeaModel {
    /**
     * <p>The new resource identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The request identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateGitMergeRequestResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateGitMergeRequestResponseBody self = new CreateGitMergeRequestResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateGitMergeRequestResponseBody setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public CreateGitMergeRequestResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
