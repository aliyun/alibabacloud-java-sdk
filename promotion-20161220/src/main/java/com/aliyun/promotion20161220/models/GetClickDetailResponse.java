// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class GetClickDetailResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetClickDetailResponseBody body;

    public static GetClickDetailResponse build(java.util.Map<String, ?> map) throws Exception {
        GetClickDetailResponse self = new GetClickDetailResponse();
        return TeaModel.build(map, self);
    }

    public GetClickDetailResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetClickDetailResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetClickDetailResponse setBody(GetClickDetailResponseBody body) {
        this.body = body;
        return this;
    }
    public GetClickDetailResponseBody getBody() {
        return this.body;
    }

}
