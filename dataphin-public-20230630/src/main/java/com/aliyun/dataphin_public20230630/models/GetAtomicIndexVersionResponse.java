// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetAtomicIndexVersionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAtomicIndexVersionResponseBody body;

    public static GetAtomicIndexVersionResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAtomicIndexVersionResponse self = new GetAtomicIndexVersionResponse();
        return TeaModel.build(map, self);
    }

    public GetAtomicIndexVersionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAtomicIndexVersionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAtomicIndexVersionResponse setBody(GetAtomicIndexVersionResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAtomicIndexVersionResponseBody getBody() {
        return this.body;
    }

}
