// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class CompleteUploadResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CompleteUploadResponseBody body;

    public static CompleteUploadResponse build(java.util.Map<String, ?> map) throws Exception {
        CompleteUploadResponse self = new CompleteUploadResponse();
        return TeaModel.build(map, self);
    }

    public CompleteUploadResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CompleteUploadResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CompleteUploadResponse setBody(CompleteUploadResponseBody body) {
        this.body = body;
        return this;
    }
    public CompleteUploadResponseBody getBody() {
        return this.body;
    }

}
