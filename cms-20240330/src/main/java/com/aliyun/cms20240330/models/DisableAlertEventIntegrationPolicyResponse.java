// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DisableAlertEventIntegrationPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DisableAlertEventIntegrationPolicyResponseBody body;

    public static DisableAlertEventIntegrationPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        DisableAlertEventIntegrationPolicyResponse self = new DisableAlertEventIntegrationPolicyResponse();
        return TeaModel.build(map, self);
    }

    public DisableAlertEventIntegrationPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DisableAlertEventIntegrationPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DisableAlertEventIntegrationPolicyResponse setBody(DisableAlertEventIntegrationPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public DisableAlertEventIntegrationPolicyResponseBody getBody() {
        return this.body;
    }

}
