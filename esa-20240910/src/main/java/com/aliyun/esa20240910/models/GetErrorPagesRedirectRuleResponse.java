// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class GetErrorPagesRedirectRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetErrorPagesRedirectRuleResponseBody body;

    public static GetErrorPagesRedirectRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        GetErrorPagesRedirectRuleResponse self = new GetErrorPagesRedirectRuleResponse();
        return TeaModel.build(map, self);
    }

    public GetErrorPagesRedirectRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetErrorPagesRedirectRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetErrorPagesRedirectRuleResponse setBody(GetErrorPagesRedirectRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public GetErrorPagesRedirectRuleResponseBody getBody() {
        return this.body;
    }

}
