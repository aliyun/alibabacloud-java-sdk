// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ExportAlertRulesResponseBody extends TeaModel {
    /**
     * <p>The list of exported alert rules. Each element is a JSON object that represents a rule. If no rules are found, an empty array is returned.</p>
     */
    @NameInMap("data")
    public java.util.List<?> data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>8d79aa18-21f9-4ff5-a6ec-ca4fd88cb718</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ExportAlertRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ExportAlertRulesResponseBody self = new ExportAlertRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public ExportAlertRulesResponseBody setData(java.util.List<?> data) {
        this.data = data;
        return this;
    }
    public java.util.List<?> getData() {
        return this.data;
    }

    public ExportAlertRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
