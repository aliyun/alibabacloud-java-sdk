// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateAlertEventIntegrationPolicyResponseBody extends TeaModel {
    /**
     * <p>The ID of the integration.</p>
     * 
     * <strong>example:</strong>
     * <p>123123123</p>
     */
    @NameInMap("alertEventIntegrationPolicyId")
    public String alertEventIntegrationPolicyId;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>111111-222-333-1111-33333</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateAlertEventIntegrationPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertEventIntegrationPolicyResponseBody self = new UpdateAlertEventIntegrationPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateAlertEventIntegrationPolicyResponseBody setAlertEventIntegrationPolicyId(String alertEventIntegrationPolicyId) {
        this.alertEventIntegrationPolicyId = alertEventIntegrationPolicyId;
        return this;
    }
    public String getAlertEventIntegrationPolicyId() {
        return this.alertEventIntegrationPolicyId;
    }

    public UpdateAlertEventIntegrationPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
