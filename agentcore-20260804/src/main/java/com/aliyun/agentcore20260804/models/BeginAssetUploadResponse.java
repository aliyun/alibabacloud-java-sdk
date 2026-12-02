// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class BeginAssetUploadResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public BeginAssetUploadResponseBody body;

    public static BeginAssetUploadResponse build(java.util.Map<String, ?> map) throws Exception {
        BeginAssetUploadResponse self = new BeginAssetUploadResponse();
        return TeaModel.build(map, self);
    }

    public BeginAssetUploadResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public BeginAssetUploadResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public BeginAssetUploadResponse setBody(BeginAssetUploadResponseBody body) {
        this.body = body;
        return this;
    }
    public BeginAssetUploadResponseBody getBody() {
        return this.body;
    }

}
