// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DeleteUserCloudAccessResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteUserCloudAccessResponseBody body;

    public static DeleteUserCloudAccessResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteUserCloudAccessResponse self = new DeleteUserCloudAccessResponse();
        return TeaModel.build(map, self);
    }

    public DeleteUserCloudAccessResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteUserCloudAccessResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteUserCloudAccessResponse setBody(DeleteUserCloudAccessResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteUserCloudAccessResponseBody getBody() {
        return this.body;
    }

}
