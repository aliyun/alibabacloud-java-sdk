// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class DeleteEnterpriseSnapshotPolicyResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>4E0B2B4F-895E-4AD8-9278-9B55A21C3B70</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DeleteEnterpriseSnapshotPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteEnterpriseSnapshotPolicyResponseBody self = new DeleteEnterpriseSnapshotPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteEnterpriseSnapshotPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
