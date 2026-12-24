// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DisableEscalationPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DisableEscalationPolicyResponseBody body;

    public static DisableEscalationPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        DisableEscalationPolicyResponse self = new DisableEscalationPolicyResponse();
        return TeaModel.build(map, self);
    }

    public DisableEscalationPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DisableEscalationPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DisableEscalationPolicyResponse setBody(DisableEscalationPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public DisableEscalationPolicyResponseBody getBody() {
        return this.body;
    }

}
