// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class OperateOdpsCatalogResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public OperateOdpsCatalogResponseBody body;

    public static OperateOdpsCatalogResponse build(java.util.Map<String, ?> map) throws Exception {
        OperateOdpsCatalogResponse self = new OperateOdpsCatalogResponse();
        return TeaModel.build(map, self);
    }

    public OperateOdpsCatalogResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public OperateOdpsCatalogResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public OperateOdpsCatalogResponse setBody(OperateOdpsCatalogResponseBody body) {
        this.body = body;
        return this;
    }
    public OperateOdpsCatalogResponseBody getBody() {
        return this.body;
    }

}
