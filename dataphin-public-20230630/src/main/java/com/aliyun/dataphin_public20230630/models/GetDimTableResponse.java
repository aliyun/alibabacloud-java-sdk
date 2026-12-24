// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetDimTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetDimTableResponseBody body;

    public static GetDimTableResponse build(java.util.Map<String, ?> map) throws Exception {
        GetDimTableResponse self = new GetDimTableResponse();
        return TeaModel.build(map, self);
    }

    public GetDimTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetDimTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetDimTableResponse setBody(GetDimTableResponseBody body) {
        this.body = body;
        return this;
    }
    public GetDimTableResponseBody getBody() {
        return this.body;
    }

}
