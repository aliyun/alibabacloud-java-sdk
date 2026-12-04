// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetLivyServerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetLivyServerResponseBody body;

    public static GetLivyServerResponse build(java.util.Map<String, ?> map) throws Exception {
        GetLivyServerResponse self = new GetLivyServerResponse();
        return TeaModel.build(map, self);
    }

    public GetLivyServerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetLivyServerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetLivyServerResponse setBody(GetLivyServerResponseBody body) {
        this.body = body;
        return this;
    }
    public GetLivyServerResponseBody getBody() {
        return this.body;
    }

}
