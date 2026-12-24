// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetObjectVersionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetObjectVersionsResponseBody body;

    public static GetObjectVersionsResponse build(java.util.Map<String, ?> map) throws Exception {
        GetObjectVersionsResponse self = new GetObjectVersionsResponse();
        return TeaModel.build(map, self);
    }

    public GetObjectVersionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetObjectVersionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetObjectVersionsResponse setBody(GetObjectVersionsResponseBody body) {
        this.body = body;
        return this;
    }
    public GetObjectVersionsResponseBody getBody() {
        return this.body;
    }

}
