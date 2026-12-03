// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CreateErrorPagesRedirectRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateErrorPagesRedirectRuleResponseBody body;

    public static CreateErrorPagesRedirectRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateErrorPagesRedirectRuleResponse self = new CreateErrorPagesRedirectRuleResponse();
        return TeaModel.build(map, self);
    }

    public CreateErrorPagesRedirectRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateErrorPagesRedirectRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateErrorPagesRedirectRuleResponse setBody(CreateErrorPagesRedirectRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateErrorPagesRedirectRuleResponseBody getBody() {
        return this.body;
    }

}
