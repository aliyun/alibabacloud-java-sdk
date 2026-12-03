// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class UpdateErrorPagesRedirectRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateErrorPagesRedirectRuleResponseBody body;

    public static UpdateErrorPagesRedirectRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateErrorPagesRedirectRuleResponse self = new UpdateErrorPagesRedirectRuleResponse();
        return TeaModel.build(map, self);
    }

    public UpdateErrorPagesRedirectRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateErrorPagesRedirectRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateErrorPagesRedirectRuleResponse setBody(UpdateErrorPagesRedirectRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateErrorPagesRedirectRuleResponseBody getBody() {
        return this.body;
    }

}
