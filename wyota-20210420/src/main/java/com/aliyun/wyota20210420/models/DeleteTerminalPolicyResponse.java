// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class DeleteTerminalPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteTerminalPolicyResponseBody body;

    public static DeleteTerminalPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteTerminalPolicyResponse self = new DeleteTerminalPolicyResponse();
        return TeaModel.build(map, self);
    }

    public DeleteTerminalPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteTerminalPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteTerminalPolicyResponse setBody(DeleteTerminalPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteTerminalPolicyResponseBody getBody() {
        return this.body;
    }

}
