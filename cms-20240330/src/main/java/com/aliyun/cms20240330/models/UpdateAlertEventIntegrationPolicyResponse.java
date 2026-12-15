// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateAlertEventIntegrationPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateAlertEventIntegrationPolicyResponseBody body;

    public static UpdateAlertEventIntegrationPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertEventIntegrationPolicyResponse self = new UpdateAlertEventIntegrationPolicyResponse();
        return TeaModel.build(map, self);
    }

    public UpdateAlertEventIntegrationPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateAlertEventIntegrationPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateAlertEventIntegrationPolicyResponse setBody(UpdateAlertEventIntegrationPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateAlertEventIntegrationPolicyResponseBody getBody() {
        return this.body;
    }

}
