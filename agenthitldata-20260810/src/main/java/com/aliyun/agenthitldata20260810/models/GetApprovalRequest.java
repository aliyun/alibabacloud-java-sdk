// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agenthitldata20260810.models;

import com.aliyun.tea.*;

public class GetApprovalRequest extends TeaModel {
    /**
     * <p>The ID of the approval request. The ID can be up to 128 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>APR-cn-hangzhou-00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("ApprovalReqId")
    public String approvalReqId;

    public static GetApprovalRequest build(java.util.Map<String, ?> map) throws Exception {
        GetApprovalRequest self = new GetApprovalRequest();
        return TeaModel.build(map, self);
    }

    public GetApprovalRequest setApprovalReqId(String approvalReqId) {
        this.approvalReqId = approvalReqId;
        return this;
    }
    public String getApprovalReqId() {
        return this.approvalReqId;
    }

}
