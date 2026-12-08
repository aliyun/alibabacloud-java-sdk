// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120.models;

import com.aliyun.tea.*;

public class ListAuditRiskRulesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAuditRiskRulesResponseBody body;

    public static ListAuditRiskRulesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAuditRiskRulesResponse self = new ListAuditRiskRulesResponse();
        return TeaModel.build(map, self);
    }

    public ListAuditRiskRulesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAuditRiskRulesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAuditRiskRulesResponse setBody(ListAuditRiskRulesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAuditRiskRulesResponseBody getBody() {
        return this.body;
    }

}
