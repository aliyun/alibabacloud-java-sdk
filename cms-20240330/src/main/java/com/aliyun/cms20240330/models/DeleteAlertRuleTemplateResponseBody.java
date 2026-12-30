// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteAlertRuleTemplateResponseBody extends TeaModel {
    /**
     * <p>The primary key ID of the custom alert rule template passed in the deletion request.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("id")
    public Long id;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>d9dbe3d6-d0af-4e69-8418-2a73bf4efb83</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DeleteAlertRuleTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteAlertRuleTemplateResponseBody self = new DeleteAlertRuleTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteAlertRuleTemplateResponseBody setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public DeleteAlertRuleTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
