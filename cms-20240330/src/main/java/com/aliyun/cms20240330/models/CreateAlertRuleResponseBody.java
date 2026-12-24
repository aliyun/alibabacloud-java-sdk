// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateAlertRuleResponseBody extends TeaModel {
    /**
     * <p>The unique ID of the newly created alert rule.</p>
     * 
     * <strong>example:</strong>
     * <p>a809e3c7-5db6-451a-80f8-bd0f07cf84a2</p>
     */
    @NameInMap("alertRuleId")
    public String alertRuleId;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>3430AE20-AFFF-597C-B553-2DF04B2933AA</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static CreateAlertRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAlertRuleResponseBody self = new CreateAlertRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAlertRuleResponseBody setAlertRuleId(String alertRuleId) {
        this.alertRuleId = alertRuleId;
        return this;
    }
    public String getAlertRuleId() {
        return this.alertRuleId;
    }

    public CreateAlertRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
