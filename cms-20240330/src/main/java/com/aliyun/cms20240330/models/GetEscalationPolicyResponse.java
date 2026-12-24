// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetEscalationPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetEscalationPolicyResponseBody body;

    public static GetEscalationPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        GetEscalationPolicyResponse self = new GetEscalationPolicyResponse();
        return TeaModel.build(map, self);
    }

    public GetEscalationPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetEscalationPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetEscalationPolicyResponse setBody(GetEscalationPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public GetEscalationPolicyResponseBody getBody() {
        return this.body;
    }

}
