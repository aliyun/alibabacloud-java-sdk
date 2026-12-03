// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class CreateUploadResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateUploadResponseBody body;

    public static CreateUploadResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateUploadResponse self = new CreateUploadResponse();
        return TeaModel.build(map, self);
    }

    public CreateUploadResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateUploadResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateUploadResponse setBody(CreateUploadResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateUploadResponseBody getBody() {
        return this.body;
    }

}
