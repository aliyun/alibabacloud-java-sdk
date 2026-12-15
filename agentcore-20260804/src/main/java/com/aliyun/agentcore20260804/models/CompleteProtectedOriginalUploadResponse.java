// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CompleteProtectedOriginalUploadResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CompleteProtectedOriginalUploadResponseBody body;

    public static CompleteProtectedOriginalUploadResponse build(java.util.Map<String, ?> map) throws Exception {
        CompleteProtectedOriginalUploadResponse self = new CompleteProtectedOriginalUploadResponse();
        return TeaModel.build(map, self);
    }

    public CompleteProtectedOriginalUploadResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CompleteProtectedOriginalUploadResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CompleteProtectedOriginalUploadResponse setBody(CompleteProtectedOriginalUploadResponseBody body) {
        this.body = body;
        return this;
    }
    public CompleteProtectedOriginalUploadResponseBody getBody() {
        return this.body;
    }

}
