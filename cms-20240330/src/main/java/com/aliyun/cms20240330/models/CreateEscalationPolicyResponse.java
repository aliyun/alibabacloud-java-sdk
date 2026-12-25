// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateEscalationPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateEscalationPolicyResponseBody body;

    public static CreateEscalationPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateEscalationPolicyResponse self = new CreateEscalationPolicyResponse();
        return TeaModel.build(map, self);
    }

    public CreateEscalationPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateEscalationPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateEscalationPolicyResponse setBody(CreateEscalationPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateEscalationPolicyResponseBody getBody() {
        return this.body;
    }

}
