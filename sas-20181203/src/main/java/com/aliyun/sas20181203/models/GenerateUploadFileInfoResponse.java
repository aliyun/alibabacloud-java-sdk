// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GenerateUploadFileInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GenerateUploadFileInfoResponseBody body;

    public static GenerateUploadFileInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        GenerateUploadFileInfoResponse self = new GenerateUploadFileInfoResponse();
        return TeaModel.build(map, self);
    }

    public GenerateUploadFileInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GenerateUploadFileInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GenerateUploadFileInfoResponse setBody(GenerateUploadFileInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public GenerateUploadFileInfoResponseBody getBody() {
        return this.body;
    }

}
