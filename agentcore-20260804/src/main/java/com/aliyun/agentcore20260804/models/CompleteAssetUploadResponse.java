// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CompleteAssetUploadResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CompleteAssetUploadResponseBody body;

    public static CompleteAssetUploadResponse build(java.util.Map<String, ?> map) throws Exception {
        CompleteAssetUploadResponse self = new CompleteAssetUploadResponse();
        return TeaModel.build(map, self);
    }

    public CompleteAssetUploadResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CompleteAssetUploadResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CompleteAssetUploadResponse setBody(CompleteAssetUploadResponseBody body) {
        this.body = body;
        return this;
    }
    public CompleteAssetUploadResponseBody getBody() {
        return this.body;
    }

}
