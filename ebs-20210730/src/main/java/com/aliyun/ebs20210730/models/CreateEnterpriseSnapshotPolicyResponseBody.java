// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class CreateEnterpriseSnapshotPolicyResponseBody extends TeaModel {
    /**
     * <p>The ID of the snapshot policy.</p>
     * 
     * <strong>example:</strong>
     * <p>esp-xxx</p>
     */
    @NameInMap("PolicyId")
    public String policyId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>F13483A9-17E2-5085-9B2E-2155B0487FF7</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateEnterpriseSnapshotPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateEnterpriseSnapshotPolicyResponseBody self = new CreateEnterpriseSnapshotPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateEnterpriseSnapshotPolicyResponseBody setPolicyId(String policyId) {
        this.policyId = policyId;
        return this;
    }
    public String getPolicyId() {
        return this.policyId;
    }

    public CreateEnterpriseSnapshotPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
