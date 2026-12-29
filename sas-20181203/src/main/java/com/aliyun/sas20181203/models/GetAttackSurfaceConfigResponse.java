// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetAttackSurfaceConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAttackSurfaceConfigResponseBody body;

    public static GetAttackSurfaceConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAttackSurfaceConfigResponse self = new GetAttackSurfaceConfigResponse();
        return TeaModel.build(map, self);
    }

    public GetAttackSurfaceConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAttackSurfaceConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAttackSurfaceConfigResponse setBody(GetAttackSurfaceConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAttackSurfaceConfigResponseBody getBody() {
        return this.body;
    }

}
