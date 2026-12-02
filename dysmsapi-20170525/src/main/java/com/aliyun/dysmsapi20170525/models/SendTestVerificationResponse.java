// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class SendTestVerificationResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SendTestVerificationResponseBody body;

    public static SendTestVerificationResponse build(java.util.Map<String, ?> map) throws Exception {
        SendTestVerificationResponse self = new SendTestVerificationResponse();
        return TeaModel.build(map, self);
    }

    public SendTestVerificationResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SendTestVerificationResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SendTestVerificationResponse setBody(SendTestVerificationResponseBody body) {
        this.body = body;
        return this;
    }
    public SendTestVerificationResponseBody getBody() {
        return this.body;
    }

}
