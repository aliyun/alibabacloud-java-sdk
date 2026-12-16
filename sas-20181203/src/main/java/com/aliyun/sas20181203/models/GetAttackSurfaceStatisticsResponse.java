// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetAttackSurfaceStatisticsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAttackSurfaceStatisticsResponseBody body;

    public static GetAttackSurfaceStatisticsResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAttackSurfaceStatisticsResponse self = new GetAttackSurfaceStatisticsResponse();
        return TeaModel.build(map, self);
    }

    public GetAttackSurfaceStatisticsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAttackSurfaceStatisticsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAttackSurfaceStatisticsResponse setBody(GetAttackSurfaceStatisticsResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAttackSurfaceStatisticsResponseBody getBody() {
        return this.body;
    }

}
