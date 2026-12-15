// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120.models;

import com.aliyun.tea.*;

public class CreateAuditRuleResponseBody extends TeaModel {
    /**
     * <p>The unique ID of the saved sensitive data detection rule.</p>
     * 
     * <strong>example:</strong>
     * <p>268</p>
     */
    @NameInMap("Id")
    public Integer id;

    /**
     * <p>The request ID. You can use this ID to locate and troubleshoot request issues.</p>
     * 
     * <strong>example:</strong>
     * <p>769FB3C1-F4C9-4******</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateAuditRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAuditRuleResponseBody self = new CreateAuditRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAuditRuleResponseBody setId(Integer id) {
        this.id = id;
        return this;
    }
    public Integer getId() {
        return this.id;
    }

    public CreateAuditRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
