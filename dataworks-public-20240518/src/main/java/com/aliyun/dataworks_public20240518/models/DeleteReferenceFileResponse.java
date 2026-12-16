// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class DeleteReferenceFileResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteReferenceFileResponseBody body;

    public static DeleteReferenceFileResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteReferenceFileResponse self = new DeleteReferenceFileResponse();
        return TeaModel.build(map, self);
    }

    public DeleteReferenceFileResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteReferenceFileResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteReferenceFileResponse setBody(DeleteReferenceFileResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteReferenceFileResponseBody getBody() {
        return this.body;
    }

}
