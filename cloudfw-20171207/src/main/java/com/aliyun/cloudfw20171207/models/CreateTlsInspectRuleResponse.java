// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudfw20171207.models;

import com.aliyun.tea.*;

public class CreateTlsInspectRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateTlsInspectRuleResponseBody body;

    public static CreateTlsInspectRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateTlsInspectRuleResponse self = new CreateTlsInspectRuleResponse();
        return TeaModel.build(map, self);
    }

    public CreateTlsInspectRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateTlsInspectRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateTlsInspectRuleResponse setBody(CreateTlsInspectRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateTlsInspectRuleResponseBody getBody() {
        return this.body;
    }

}
