// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetAlertRuleTemplateResponseBody extends TeaModel {
    /**
     * <p>The details of the queried alert rule template.</p>
     */
    @NameInMap("data")
    public AlertRuleTemplate data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>A83F1C42-6B5E-4D19-9F02-78C0A1B3D5E7</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetAlertRuleTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAlertRuleTemplateResponseBody self = new GetAlertRuleTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAlertRuleTemplateResponseBody setData(AlertRuleTemplate data) {
        this.data = data;
        return this;
    }
    public AlertRuleTemplate getData() {
        return this.data;
    }

    public GetAlertRuleTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
