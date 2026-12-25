// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ExportInventoryAssetResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ExportInventoryAssetResponseBody body;

    public static ExportInventoryAssetResponse build(java.util.Map<String, ?> map) throws Exception {
        ExportInventoryAssetResponse self = new ExportInventoryAssetResponse();
        return TeaModel.build(map, self);
    }

    public ExportInventoryAssetResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ExportInventoryAssetResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ExportInventoryAssetResponse setBody(ExportInventoryAssetResponseBody body) {
        this.body = body;
        return this;
    }
    public ExportInventoryAssetResponseBody getBody() {
        return this.body;
    }

}
