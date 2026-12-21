// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120.models;

import com.aliyun.tea.*;

public class CreateDataAssetResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateDataAssetResponseBody body;

    public static CreateDataAssetResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateDataAssetResponse self = new CreateDataAssetResponse();
        return TeaModel.build(map, self);
    }

    public CreateDataAssetResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateDataAssetResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateDataAssetResponse setBody(CreateDataAssetResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateDataAssetResponseBody getBody() {
        return this.body;
    }

}
