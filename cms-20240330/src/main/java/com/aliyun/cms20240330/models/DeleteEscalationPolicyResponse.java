// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteEscalationPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteEscalationPolicyResponseBody body;

    public static DeleteEscalationPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteEscalationPolicyResponse self = new DeleteEscalationPolicyResponse();
        return TeaModel.build(map, self);
    }

    public DeleteEscalationPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteEscalationPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteEscalationPolicyResponse setBody(DeleteEscalationPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteEscalationPolicyResponseBody getBody() {
        return this.body;
    }

}
