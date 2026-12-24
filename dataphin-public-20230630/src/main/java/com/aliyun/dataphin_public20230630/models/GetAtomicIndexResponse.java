// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetAtomicIndexResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAtomicIndexResponseBody body;

    public static GetAtomicIndexResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAtomicIndexResponse self = new GetAtomicIndexResponse();
        return TeaModel.build(map, self);
    }

    public GetAtomicIndexResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAtomicIndexResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAtomicIndexResponse setBody(GetAtomicIndexResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAtomicIndexResponseBody getBody() {
        return this.body;
    }

}
