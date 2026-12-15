// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class DeleteContextModelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteContextModelResponseBody body;

    public static DeleteContextModelResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteContextModelResponse self = new DeleteContextModelResponse();
        return TeaModel.build(map, self);
    }

    public DeleteContextModelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteContextModelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteContextModelResponse setBody(DeleteContextModelResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteContextModelResponseBody getBody() {
        return this.body;
    }

}
