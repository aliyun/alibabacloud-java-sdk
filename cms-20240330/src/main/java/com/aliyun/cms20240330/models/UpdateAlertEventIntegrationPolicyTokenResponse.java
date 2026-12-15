// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateAlertEventIntegrationPolicyTokenResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateAlertEventIntegrationPolicyTokenResponseBody body;

    public static UpdateAlertEventIntegrationPolicyTokenResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertEventIntegrationPolicyTokenResponse self = new UpdateAlertEventIntegrationPolicyTokenResponse();
        return TeaModel.build(map, self);
    }

    public UpdateAlertEventIntegrationPolicyTokenResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateAlertEventIntegrationPolicyTokenResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateAlertEventIntegrationPolicyTokenResponse setBody(UpdateAlertEventIntegrationPolicyTokenResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateAlertEventIntegrationPolicyTokenResponseBody getBody() {
        return this.body;
    }

}
