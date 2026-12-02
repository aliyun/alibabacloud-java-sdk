// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class DeleteAssetResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteAssetResponseBody body;

    public static DeleteAssetResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteAssetResponse self = new DeleteAssetResponse();
        return TeaModel.build(map, self);
    }

    public DeleteAssetResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteAssetResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteAssetResponse setBody(DeleteAssetResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteAssetResponseBody getBody() {
        return this.body;
    }

}
