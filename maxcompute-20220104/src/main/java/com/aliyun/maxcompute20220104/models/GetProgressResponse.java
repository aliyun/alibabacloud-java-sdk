// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetProgressResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetProgressResponseBody body;

    public static GetProgressResponse build(java.util.Map<String, ?> map) throws Exception {
        GetProgressResponse self = new GetProgressResponse();
        return TeaModel.build(map, self);
    }

    public GetProgressResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetProgressResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetProgressResponse setBody(GetProgressResponseBody body) {
        this.body = body;
        return this;
    }
    public GetProgressResponseBody getBody() {
        return this.body;
    }

}
