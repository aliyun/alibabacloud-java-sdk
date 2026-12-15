// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UploadProtectedOriginalResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UploadProtectedOriginalResponseBody body;

    public static UploadProtectedOriginalResponse build(java.util.Map<String, ?> map) throws Exception {
        UploadProtectedOriginalResponse self = new UploadProtectedOriginalResponse();
        return TeaModel.build(map, self);
    }

    public UploadProtectedOriginalResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UploadProtectedOriginalResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UploadProtectedOriginalResponse setBody(UploadProtectedOriginalResponseBody body) {
        this.body = body;
        return this;
    }
    public UploadProtectedOriginalResponseBody getBody() {
        return this.body;
    }

}
