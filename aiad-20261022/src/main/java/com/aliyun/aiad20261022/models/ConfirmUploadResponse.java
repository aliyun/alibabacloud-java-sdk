// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class ConfirmUploadResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ConfirmUploadResponseBody body;

    public static ConfirmUploadResponse build(java.util.Map<String, ?> map) throws Exception {
        ConfirmUploadResponse self = new ConfirmUploadResponse();
        return TeaModel.build(map, self);
    }

    public ConfirmUploadResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ConfirmUploadResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ConfirmUploadResponse setBody(ConfirmUploadResponseBody body) {
        this.body = body;
        return this;
    }
    public ConfirmUploadResponseBody getBody() {
        return this.body;
    }

}
