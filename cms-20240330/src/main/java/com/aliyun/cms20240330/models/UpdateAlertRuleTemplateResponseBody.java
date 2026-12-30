// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateAlertRuleTemplateResponseBody extends TeaModel {
    /**
     * <p>The updated alert rule template.</p>
     */
    @NameInMap("data")
    public AlertRuleTemplate data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>a553bbf8-4899-4532-820a-b2836567659d</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateAlertRuleTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertRuleTemplateResponseBody self = new UpdateAlertRuleTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateAlertRuleTemplateResponseBody setData(AlertRuleTemplate data) {
        this.data = data;
        return this;
    }
    public AlertRuleTemplate getData() {
        return this.data;
    }

    public UpdateAlertRuleTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
