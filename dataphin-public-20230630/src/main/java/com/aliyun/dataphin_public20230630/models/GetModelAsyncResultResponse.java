// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetModelAsyncResultResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetModelAsyncResultResponseBody body;

    public static GetModelAsyncResultResponse build(java.util.Map<String, ?> map) throws Exception {
        GetModelAsyncResultResponse self = new GetModelAsyncResultResponse();
        return TeaModel.build(map, self);
    }

    public GetModelAsyncResultResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetModelAsyncResultResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetModelAsyncResultResponse setBody(GetModelAsyncResultResponseBody body) {
        this.body = body;
        return this;
    }
    public GetModelAsyncResultResponseBody getBody() {
        return this.body;
    }

}
