// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateAlertEventIntegrationPolicyTokenResponseBody extends TeaModel {
    /**
     * <p>The integration ID.</p>
     * 
     * <strong>example:</strong>
     * <p>123123123123</p>
     */
    @NameInMap("alertEventIntegrationPolicyId")
    public String alertEventIntegrationPolicyId;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>264C3E89-XXXX-XXXX-XXXX-CE9C2196C7DC</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateAlertEventIntegrationPolicyTokenResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertEventIntegrationPolicyTokenResponseBody self = new UpdateAlertEventIntegrationPolicyTokenResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateAlertEventIntegrationPolicyTokenResponseBody setAlertEventIntegrationPolicyId(String alertEventIntegrationPolicyId) {
        this.alertEventIntegrationPolicyId = alertEventIntegrationPolicyId;
        return this;
    }
    public String getAlertEventIntegrationPolicyId() {
        return this.alertEventIntegrationPolicyId;
    }

    public UpdateAlertEventIntegrationPolicyTokenResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
