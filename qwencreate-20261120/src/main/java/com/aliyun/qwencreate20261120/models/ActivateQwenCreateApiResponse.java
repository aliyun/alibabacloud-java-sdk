// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwencreate20261120.models;

import com.aliyun.tea.*;

public class ActivateQwenCreateApiResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ActivateQwenCreateApiResponseBody body;

    public static ActivateQwenCreateApiResponse build(java.util.Map<String, ?> map) throws Exception {
        ActivateQwenCreateApiResponse self = new ActivateQwenCreateApiResponse();
        return TeaModel.build(map, self);
    }

    public ActivateQwenCreateApiResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ActivateQwenCreateApiResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ActivateQwenCreateApiResponse setBody(ActivateQwenCreateApiResponseBody body) {
        this.body = body;
        return this;
    }
    public ActivateQwenCreateApiResponseBody getBody() {
        return this.body;
    }

}
