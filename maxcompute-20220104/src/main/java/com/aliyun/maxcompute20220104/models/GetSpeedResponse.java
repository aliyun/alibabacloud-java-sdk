// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetSpeedResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSpeedResponseBody body;

    public static GetSpeedResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSpeedResponse self = new GetSpeedResponse();
        return TeaModel.build(map, self);
    }

    public GetSpeedResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSpeedResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSpeedResponse setBody(GetSpeedResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSpeedResponseBody getBody() {
        return this.body;
    }

}
