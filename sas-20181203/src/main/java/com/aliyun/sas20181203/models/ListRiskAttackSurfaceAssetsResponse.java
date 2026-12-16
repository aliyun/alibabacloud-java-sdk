// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListRiskAttackSurfaceAssetsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListRiskAttackSurfaceAssetsResponseBody body;

    public static ListRiskAttackSurfaceAssetsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListRiskAttackSurfaceAssetsResponse self = new ListRiskAttackSurfaceAssetsResponse();
        return TeaModel.build(map, self);
    }

    public ListRiskAttackSurfaceAssetsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListRiskAttackSurfaceAssetsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListRiskAttackSurfaceAssetsResponse setBody(ListRiskAttackSurfaceAssetsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListRiskAttackSurfaceAssetsResponseBody getBody() {
        return this.body;
    }

}
