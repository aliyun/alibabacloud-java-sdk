// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpsertContextModelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpsertContextModelResponseBody body;

    public static UpsertContextModelResponse build(java.util.Map<String, ?> map) throws Exception {
        UpsertContextModelResponse self = new UpsertContextModelResponse();
        return TeaModel.build(map, self);
    }

    public UpsertContextModelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpsertContextModelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpsertContextModelResponse setBody(UpsertContextModelResponseBody body) {
        this.body = body;
        return this;
    }
    public UpsertContextModelResponseBody getBody() {
        return this.body;
    }

}
