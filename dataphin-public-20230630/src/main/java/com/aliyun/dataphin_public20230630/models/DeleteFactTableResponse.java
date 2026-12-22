// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteFactTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteFactTableResponseBody body;

    public static DeleteFactTableResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteFactTableResponse self = new DeleteFactTableResponse();
        return TeaModel.build(map, self);
    }

    public DeleteFactTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteFactTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteFactTableResponse setBody(DeleteFactTableResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteFactTableResponseBody getBody() {
        return this.body;
    }

}
