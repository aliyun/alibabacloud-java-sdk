// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class InitSasPostPaidAsyncResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public InitSasPostPaidAsyncResponseBody body;

    public static InitSasPostPaidAsyncResponse build(java.util.Map<String, ?> map) throws Exception {
        InitSasPostPaidAsyncResponse self = new InitSasPostPaidAsyncResponse();
        return TeaModel.build(map, self);
    }

    public InitSasPostPaidAsyncResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public InitSasPostPaidAsyncResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public InitSasPostPaidAsyncResponse setBody(InitSasPostPaidAsyncResponseBody body) {
        this.body = body;
        return this;
    }
    public InitSasPostPaidAsyncResponseBody getBody() {
        return this.body;
    }

}
