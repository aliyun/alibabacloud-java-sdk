// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteDimTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteDimTableResponseBody body;

    public static DeleteDimTableResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteDimTableResponse self = new DeleteDimTableResponse();
        return TeaModel.build(map, self);
    }

    public DeleteDimTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteDimTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteDimTableResponse setBody(DeleteDimTableResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteDimTableResponseBody getBody() {
        return this.body;
    }

}
