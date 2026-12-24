// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class PatchAlertRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public PatchAlertRuleResponseBody body;

    public static PatchAlertRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        PatchAlertRuleResponse self = new PatchAlertRuleResponse();
        return TeaModel.build(map, self);
    }

    public PatchAlertRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public PatchAlertRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public PatchAlertRuleResponse setBody(PatchAlertRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public PatchAlertRuleResponseBody getBody() {
        return this.body;
    }

}
