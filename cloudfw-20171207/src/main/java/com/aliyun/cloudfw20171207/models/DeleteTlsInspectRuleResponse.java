// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudfw20171207.models;

import com.aliyun.tea.*;

public class DeleteTlsInspectRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteTlsInspectRuleResponseBody body;

    public static DeleteTlsInspectRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteTlsInspectRuleResponse self = new DeleteTlsInspectRuleResponse();
        return TeaModel.build(map, self);
    }

    public DeleteTlsInspectRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteTlsInspectRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteTlsInspectRuleResponse setBody(DeleteTlsInspectRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteTlsInspectRuleResponseBody getBody() {
        return this.body;
    }

}
