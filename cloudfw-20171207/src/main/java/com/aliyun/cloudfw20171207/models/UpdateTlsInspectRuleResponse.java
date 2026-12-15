// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudfw20171207.models;

import com.aliyun.tea.*;

public class UpdateTlsInspectRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateTlsInspectRuleResponseBody body;

    public static UpdateTlsInspectRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateTlsInspectRuleResponse self = new UpdateTlsInspectRuleResponse();
        return TeaModel.build(map, self);
    }

    public UpdateTlsInspectRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateTlsInspectRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateTlsInspectRuleResponse setBody(UpdateTlsInspectRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateTlsInspectRuleResponseBody getBody() {
        return this.body;
    }

}
