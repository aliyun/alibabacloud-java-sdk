// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateAlertEventIntegrationPolicyResponseBody extends TeaModel {
    /**
     * <p>The returned ID string.</p>
     * 
     * <strong>example:</strong>
     * <p>41ebd9ef8b614829bcb492af2c941a3f</p>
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

    public static CreateAlertEventIntegrationPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAlertEventIntegrationPolicyResponseBody self = new CreateAlertEventIntegrationPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAlertEventIntegrationPolicyResponseBody setAlertEventIntegrationPolicyId(String alertEventIntegrationPolicyId) {
        this.alertEventIntegrationPolicyId = alertEventIntegrationPolicyId;
        return this;
    }
    public String getAlertEventIntegrationPolicyId() {
        return this.alertEventIntegrationPolicyId;
    }

    public CreateAlertEventIntegrationPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
