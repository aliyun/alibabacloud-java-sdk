// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoMvDetailResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAutoMvDetailResponseBody body;

    public static GetAutoMvDetailResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAutoMvDetailResponse self = new GetAutoMvDetailResponse();
        return TeaModel.build(map, self);
    }

    public GetAutoMvDetailResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAutoMvDetailResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAutoMvDetailResponse setBody(GetAutoMvDetailResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAutoMvDetailResponseBody getBody() {
        return this.body;
    }

}
