// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class DeleteRCSAssetResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteRCSAssetResponseBody body;

    public static DeleteRCSAssetResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteRCSAssetResponse self = new DeleteRCSAssetResponse();
        return TeaModel.build(map, self);
    }

    public DeleteRCSAssetResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteRCSAssetResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteRCSAssetResponse setBody(DeleteRCSAssetResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteRCSAssetResponseBody getBody() {
        return this.body;
    }

}
