// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableAlertRulesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EnableAlertRulesResponseBody body;

    public static EnableAlertRulesResponse build(java.util.Map<String, ?> map) throws Exception {
        EnableAlertRulesResponse self = new EnableAlertRulesResponse();
        return TeaModel.build(map, self);
    }

    public EnableAlertRulesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EnableAlertRulesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EnableAlertRulesResponse setBody(EnableAlertRulesResponseBody body) {
        this.body = body;
        return this;
    }
    public EnableAlertRulesResponseBody getBody() {
        return this.body;
    }

}
