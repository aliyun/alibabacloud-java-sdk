// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpsertSourceModelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpsertSourceModelResponseBody body;

    public static UpsertSourceModelResponse build(java.util.Map<String, ?> map) throws Exception {
        UpsertSourceModelResponse self = new UpsertSourceModelResponse();
        return TeaModel.build(map, self);
    }

    public UpsertSourceModelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpsertSourceModelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpsertSourceModelResponse setBody(UpsertSourceModelResponseBody body) {
        this.body = body;
        return this;
    }
    public UpsertSourceModelResponseBody getBody() {
        return this.body;
    }

}
