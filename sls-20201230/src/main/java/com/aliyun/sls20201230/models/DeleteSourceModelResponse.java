// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class DeleteSourceModelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteSourceModelResponseBody body;

    public static DeleteSourceModelResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteSourceModelResponse self = new DeleteSourceModelResponse();
        return TeaModel.build(map, self);
    }

    public DeleteSourceModelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteSourceModelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteSourceModelResponse setBody(DeleteSourceModelResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteSourceModelResponseBody getBody() {
        return this.body;
    }

}
