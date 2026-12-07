// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class GetOrCreateAgwBindTokenResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetOrCreateAgwBindTokenResponseBody body;

    public static GetOrCreateAgwBindTokenResponse build(java.util.Map<String, ?> map) throws Exception {
        GetOrCreateAgwBindTokenResponse self = new GetOrCreateAgwBindTokenResponse();
        return TeaModel.build(map, self);
    }

    public GetOrCreateAgwBindTokenResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetOrCreateAgwBindTokenResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetOrCreateAgwBindTokenResponse setBody(GetOrCreateAgwBindTokenResponseBody body) {
        this.body = body;
        return this;
    }
    public GetOrCreateAgwBindTokenResponseBody getBody() {
        return this.body;
    }

}
