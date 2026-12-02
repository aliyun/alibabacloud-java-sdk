// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateAssetResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateAssetResponseBody body;

    public static UpdateAssetResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateAssetResponse self = new UpdateAssetResponse();
        return TeaModel.build(map, self);
    }

    public UpdateAssetResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateAssetResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateAssetResponse setBody(UpdateAssetResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateAssetResponseBody getBody() {
        return this.body;
    }

}
