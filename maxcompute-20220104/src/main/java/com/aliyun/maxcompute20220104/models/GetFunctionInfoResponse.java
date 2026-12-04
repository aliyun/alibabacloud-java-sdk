// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetFunctionInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetFunctionInfoResponseBody body;

    public static GetFunctionInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        GetFunctionInfoResponse self = new GetFunctionInfoResponse();
        return TeaModel.build(map, self);
    }

    public GetFunctionInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetFunctionInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetFunctionInfoResponse setBody(GetFunctionInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public GetFunctionInfoResponseBody getBody() {
        return this.body;
    }

}
