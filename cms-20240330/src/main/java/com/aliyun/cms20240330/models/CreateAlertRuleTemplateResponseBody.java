// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateAlertRuleTemplateResponseBody extends TeaModel {
    /**
     * <p>The alert rule template information returned upon successful creation.</p>
     */
    @NameInMap("data")
    public AlertRuleTemplate data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>A73C8D61-5B24-4FA1-9C62-0B3D5478E21F</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static CreateAlertRuleTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAlertRuleTemplateResponseBody self = new CreateAlertRuleTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAlertRuleTemplateResponseBody setData(AlertRuleTemplate data) {
        this.data = data;
        return this;
    }
    public AlertRuleTemplate getData() {
        return this.data;
    }

    public CreateAlertRuleTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
