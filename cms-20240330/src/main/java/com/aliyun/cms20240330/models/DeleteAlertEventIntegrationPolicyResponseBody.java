// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteAlertEventIntegrationPolicyResponseBody extends TeaModel {
    /**
     * <p>The ID of the integration.</p>
     * 
     * <strong>example:</strong>
     * <p>11ebd9ef8b614829bcb492af2c941a3f</p>
     */
    @NameInMap("alertEventIntegrationPolicyId")
    public String alertEventIntegrationPolicyId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>123-0F43-23423-AC43-34234</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DeleteAlertEventIntegrationPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteAlertEventIntegrationPolicyResponseBody self = new DeleteAlertEventIntegrationPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteAlertEventIntegrationPolicyResponseBody setAlertEventIntegrationPolicyId(String alertEventIntegrationPolicyId) {
        this.alertEventIntegrationPolicyId = alertEventIntegrationPolicyId;
        return this;
    }
    public String getAlertEventIntegrationPolicyId() {
        return this.alertEventIntegrationPolicyId;
    }

    public DeleteAlertEventIntegrationPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
