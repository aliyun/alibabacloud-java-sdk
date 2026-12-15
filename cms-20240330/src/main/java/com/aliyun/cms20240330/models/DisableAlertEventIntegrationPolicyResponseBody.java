// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DisableAlertEventIntegrationPolicyResponseBody extends TeaModel {
    /**
     * <p>The ID of the paused integration.</p>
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
     * <p>123-123-234-345-123</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DisableAlertEventIntegrationPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DisableAlertEventIntegrationPolicyResponseBody self = new DisableAlertEventIntegrationPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public DisableAlertEventIntegrationPolicyResponseBody setAlertEventIntegrationPolicyId(String alertEventIntegrationPolicyId) {
        this.alertEventIntegrationPolicyId = alertEventIntegrationPolicyId;
        return this;
    }
    public String getAlertEventIntegrationPolicyId() {
        return this.alertEventIntegrationPolicyId;
    }

    public DisableAlertEventIntegrationPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
