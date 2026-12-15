// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetAlertEventIntegrationPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAlertEventIntegrationPolicyResponseBody body;

    public static GetAlertEventIntegrationPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAlertEventIntegrationPolicyResponse self = new GetAlertEventIntegrationPolicyResponse();
        return TeaModel.build(map, self);
    }

    public GetAlertEventIntegrationPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAlertEventIntegrationPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAlertEventIntegrationPolicyResponse setBody(GetAlertEventIntegrationPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAlertEventIntegrationPolicyResponseBody getBody() {
        return this.body;
    }

}
