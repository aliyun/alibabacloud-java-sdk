// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class DeleteLivyServerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteLivyServerResponseBody body;

    public static DeleteLivyServerResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteLivyServerResponse self = new DeleteLivyServerResponse();
        return TeaModel.build(map, self);
    }

    public DeleteLivyServerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteLivyServerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteLivyServerResponse setBody(DeleteLivyServerResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteLivyServerResponseBody getBody() {
        return this.body;
    }

}
