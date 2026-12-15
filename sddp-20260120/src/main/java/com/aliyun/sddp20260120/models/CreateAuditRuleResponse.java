// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120.models;

import com.aliyun.tea.*;

public class CreateAuditRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateAuditRuleResponseBody body;

    public static CreateAuditRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateAuditRuleResponse self = new CreateAuditRuleResponse();
        return TeaModel.build(map, self);
    }

    public CreateAuditRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateAuditRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateAuditRuleResponse setBody(CreateAuditRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateAuditRuleResponseBody getBody() {
        return this.body;
    }

}
