// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateCaasmAssetStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateCaasmAssetStatusResponseBody body;

    public static UpdateCaasmAssetStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateCaasmAssetStatusResponse self = new UpdateCaasmAssetStatusResponse();
        return TeaModel.build(map, self);
    }

    public UpdateCaasmAssetStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateCaasmAssetStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateCaasmAssetStatusResponse setBody(UpdateCaasmAssetStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateCaasmAssetStatusResponseBody getBody() {
        return this.body;
    }

}
