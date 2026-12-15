// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableAlertEventIntegrationPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EnableAlertEventIntegrationPolicyResponseBody body;

    public static EnableAlertEventIntegrationPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        EnableAlertEventIntegrationPolicyResponse self = new EnableAlertEventIntegrationPolicyResponse();
        return TeaModel.build(map, self);
    }

    public EnableAlertEventIntegrationPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EnableAlertEventIntegrationPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EnableAlertEventIntegrationPolicyResponse setBody(EnableAlertEventIntegrationPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public EnableAlertEventIntegrationPolicyResponseBody getBody() {
        return this.body;
    }

}
