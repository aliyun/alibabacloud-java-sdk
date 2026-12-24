// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableEscalationPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EnableEscalationPolicyResponseBody body;

    public static EnableEscalationPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        EnableEscalationPolicyResponse self = new EnableEscalationPolicyResponse();
        return TeaModel.build(map, self);
    }

    public EnableEscalationPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EnableEscalationPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EnableEscalationPolicyResponse setBody(EnableEscalationPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public EnableEscalationPolicyResponseBody getBody() {
        return this.body;
    }

}
