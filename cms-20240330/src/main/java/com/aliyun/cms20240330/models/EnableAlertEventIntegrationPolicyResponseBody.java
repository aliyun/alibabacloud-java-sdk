// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableAlertEventIntegrationPolicyResponseBody extends TeaModel {
    /**
     * <p>The returned integration ID.</p>
     * 
     * <strong>example:</strong>
     * <p>11ebd9ef8b614829bcb492af2c941a3f</p>
     */
    @NameInMap("alertEventIntegrationPolicyId")
    public String alertEventIntegrationPolicyId;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>123-0F43-23423-AC43-34234</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static EnableAlertEventIntegrationPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        EnableAlertEventIntegrationPolicyResponseBody self = new EnableAlertEventIntegrationPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public EnableAlertEventIntegrationPolicyResponseBody setAlertEventIntegrationPolicyId(String alertEventIntegrationPolicyId) {
        this.alertEventIntegrationPolicyId = alertEventIntegrationPolicyId;
        return this;
    }
    public String getAlertEventIntegrationPolicyId() {
        return this.alertEventIntegrationPolicyId;
    }

    public EnableAlertEventIntegrationPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
