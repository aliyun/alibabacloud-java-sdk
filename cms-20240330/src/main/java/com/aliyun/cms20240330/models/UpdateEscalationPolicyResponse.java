// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateEscalationPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateEscalationPolicyResponseBody body;

    public static UpdateEscalationPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateEscalationPolicyResponse self = new UpdateEscalationPolicyResponse();
        return TeaModel.build(map, self);
    }

    public UpdateEscalationPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateEscalationPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateEscalationPolicyResponse setBody(UpdateEscalationPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateEscalationPolicyResponseBody getBody() {
        return this.body;
    }

}
