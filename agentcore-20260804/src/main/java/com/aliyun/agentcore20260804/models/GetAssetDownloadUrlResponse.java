// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetAssetDownloadUrlResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAssetDownloadUrlResponseBody body;

    public static GetAssetDownloadUrlResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAssetDownloadUrlResponse self = new GetAssetDownloadUrlResponse();
        return TeaModel.build(map, self);
    }

    public GetAssetDownloadUrlResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAssetDownloadUrlResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAssetDownloadUrlResponse setBody(GetAssetDownloadUrlResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAssetDownloadUrlResponseBody getBody() {
        return this.body;
    }

}
