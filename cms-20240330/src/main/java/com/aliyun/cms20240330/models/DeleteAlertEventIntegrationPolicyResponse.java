// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteAlertEventIntegrationPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteAlertEventIntegrationPolicyResponseBody body;

    public static DeleteAlertEventIntegrationPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteAlertEventIntegrationPolicyResponse self = new DeleteAlertEventIntegrationPolicyResponse();
        return TeaModel.build(map, self);
    }

    public DeleteAlertEventIntegrationPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteAlertEventIntegrationPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteAlertEventIntegrationPolicyResponse setBody(DeleteAlertEventIntegrationPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteAlertEventIntegrationPolicyResponseBody getBody() {
        return this.body;
    }

}
