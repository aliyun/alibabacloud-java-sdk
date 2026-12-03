// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class DeleteErrorPagesRedirectRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteErrorPagesRedirectRuleResponseBody body;

    public static DeleteErrorPagesRedirectRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteErrorPagesRedirectRuleResponse self = new DeleteErrorPagesRedirectRuleResponse();
        return TeaModel.build(map, self);
    }

    public DeleteErrorPagesRedirectRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteErrorPagesRedirectRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteErrorPagesRedirectRuleResponse setBody(DeleteErrorPagesRedirectRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteErrorPagesRedirectRuleResponseBody getBody() {
        return this.body;
    }

}
