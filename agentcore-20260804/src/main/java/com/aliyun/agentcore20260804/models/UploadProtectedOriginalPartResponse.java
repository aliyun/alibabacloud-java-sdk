// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UploadProtectedOriginalPartResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UploadProtectedOriginalPartResponseBody body;

    public static UploadProtectedOriginalPartResponse build(java.util.Map<String, ?> map) throws Exception {
        UploadProtectedOriginalPartResponse self = new UploadProtectedOriginalPartResponse();
        return TeaModel.build(map, self);
    }

    public UploadProtectedOriginalPartResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UploadProtectedOriginalPartResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UploadProtectedOriginalPartResponse setBody(UploadProtectedOriginalPartResponseBody body) {
        this.body = body;
        return this;
    }
    public UploadProtectedOriginalPartResponseBody getBody() {
        return this.body;
    }

}
