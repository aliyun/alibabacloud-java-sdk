// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteResourceWithEnvResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteResourceWithEnvResponseBody body;

    public static DeleteResourceWithEnvResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteResourceWithEnvResponse self = new DeleteResourceWithEnvResponse();
        return TeaModel.build(map, self);
    }

    public DeleteResourceWithEnvResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteResourceWithEnvResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteResourceWithEnvResponse setBody(DeleteResourceWithEnvResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteResourceWithEnvResponseBody getBody() {
        return this.body;
    }

}
