// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateAlertEventIntegrationPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateAlertEventIntegrationPolicyResponseBody body;

    public static CreateAlertEventIntegrationPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateAlertEventIntegrationPolicyResponse self = new CreateAlertEventIntegrationPolicyResponse();
        return TeaModel.build(map, self);
    }

    public CreateAlertEventIntegrationPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateAlertEventIntegrationPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateAlertEventIntegrationPolicyResponse setBody(CreateAlertEventIntegrationPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateAlertEventIntegrationPolicyResponseBody getBody() {
        return this.body;
    }

}
