// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class SendItsmVerifyCodeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SendItsmVerifyCodeResponseBody body;

    public static SendItsmVerifyCodeResponse build(java.util.Map<String, ?> map) throws Exception {
        SendItsmVerifyCodeResponse self = new SendItsmVerifyCodeResponse();
        return TeaModel.build(map, self);
    }

    public SendItsmVerifyCodeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SendItsmVerifyCodeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SendItsmVerifyCodeResponse setBody(SendItsmVerifyCodeResponseBody body) {
        this.body = body;
        return this;
    }
    public SendItsmVerifyCodeResponseBody getBody() {
        return this.body;
    }

}
