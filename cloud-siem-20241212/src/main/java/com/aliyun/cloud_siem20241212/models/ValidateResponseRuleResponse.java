// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class ValidateResponseRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ValidateResponseRuleResponseBody body;

    public static ValidateResponseRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        ValidateResponseRuleResponse self = new ValidateResponseRuleResponse();
        return TeaModel.build(map, self);
    }

    public ValidateResponseRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ValidateResponseRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ValidateResponseRuleResponse setBody(ValidateResponseRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public ValidateResponseRuleResponseBody getBody() {
        return this.body;
    }

}
