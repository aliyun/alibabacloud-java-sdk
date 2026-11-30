// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.green20220302.models;

import com.aliyun.tea.*;

public class MultiModalAsyncCancelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public MultiModalAsyncCancelResponseBody body;

    public static MultiModalAsyncCancelResponse build(java.util.Map<String, ?> map) throws Exception {
        MultiModalAsyncCancelResponse self = new MultiModalAsyncCancelResponse();
        return TeaModel.build(map, self);
    }

    public MultiModalAsyncCancelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public MultiModalAsyncCancelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public MultiModalAsyncCancelResponse setBody(MultiModalAsyncCancelResponseBody body) {
        this.body = body;
        return this;
    }
    public MultiModalAsyncCancelResponseBody getBody() {
        return this.body;
    }

}
