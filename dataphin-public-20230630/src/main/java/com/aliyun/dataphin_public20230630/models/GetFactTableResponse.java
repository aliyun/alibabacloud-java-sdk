// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetFactTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetFactTableResponseBody body;

    public static GetFactTableResponse build(java.util.Map<String, ?> map) throws Exception {
        GetFactTableResponse self = new GetFactTableResponse();
        return TeaModel.build(map, self);
    }

    public GetFactTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetFactTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetFactTableResponse setBody(GetFactTableResponseBody body) {
        this.body = body;
        return this;
    }
    public GetFactTableResponseBody getBody() {
        return this.body;
    }

}
