// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateAlertRuleResponseBody extends TeaModel {
    /**
     * <p>The ID of the created alert rule. You can pass this ID to <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/GetAlertRule">GetAlertRule</a> to query the rule details.</p>
     * 
     * <strong>example:</strong>
     * <p>123123</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The ID of the request. You can use the ID to locate logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A6C6B486-E3A2-5D52-9E76-D9380485D946</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateAlertRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAlertRuleResponseBody self = new CreateAlertRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAlertRuleResponseBody setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public CreateAlertRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
