// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agenthitldata20260810.models;

import com.aliyun.tea.*;

public class ProcessApprovalResponseBody extends TeaModel {
    /**
     * <p>The ID of the API request, which is used to correlate requests and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000002</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The approval status after the action is performed. Valid values:</p>
     * <ul>
     * <li>APPROVED: The request is approved.</li>
     * <li>REJECTED: The request is rejected.</li>
     * <li>RECALLED: The request is recalled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>APPROVED</p>
     */
    @NameInMap("Status")
    public String status;

    public static ProcessApprovalResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ProcessApprovalResponseBody self = new ProcessApprovalResponseBody();
        return TeaModel.build(map, self);
    }

    public ProcessApprovalResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ProcessApprovalResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
