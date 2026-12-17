// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20180501.models;

import com.aliyun.tea.*;

public class SendRcsMessageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SendRcsMessageResponseBody body;

    public static SendRcsMessageResponse build(java.util.Map<String, ?> map) throws Exception {
        SendRcsMessageResponse self = new SendRcsMessageResponse();
        return TeaModel.build(map, self);
    }

    public SendRcsMessageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SendRcsMessageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SendRcsMessageResponse setBody(SendRcsMessageResponseBody body) {
        this.body = body;
        return this;
    }
    public SendRcsMessageResponseBody getBody() {
        return this.body;
    }

}
