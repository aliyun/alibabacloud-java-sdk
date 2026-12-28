// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpUpdateTemplateRuleStatusResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the request. You can use this ID to query call records.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the switch update and rule publishing for the model are successful. A value of true indicates success.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static SddpUpdateTemplateRuleStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpUpdateTemplateRuleStatusResponseBody self = new SddpUpdateTemplateRuleStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpUpdateTemplateRuleStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SddpUpdateTemplateRuleStatusResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
