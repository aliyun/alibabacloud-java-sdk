// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class CreateRCSAssetResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateRCSAssetResponseBody body;

    public static CreateRCSAssetResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateRCSAssetResponse self = new CreateRCSAssetResponse();
        return TeaModel.build(map, self);
    }

    public CreateRCSAssetResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateRCSAssetResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateRCSAssetResponse setBody(CreateRCSAssetResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateRCSAssetResponseBody getBody() {
        return this.body;
    }

}
