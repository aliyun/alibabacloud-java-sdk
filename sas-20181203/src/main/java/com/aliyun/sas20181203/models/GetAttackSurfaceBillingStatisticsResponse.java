// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetAttackSurfaceBillingStatisticsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAttackSurfaceBillingStatisticsResponseBody body;

    public static GetAttackSurfaceBillingStatisticsResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAttackSurfaceBillingStatisticsResponse self = new GetAttackSurfaceBillingStatisticsResponse();
        return TeaModel.build(map, self);
    }

    public GetAttackSurfaceBillingStatisticsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAttackSurfaceBillingStatisticsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAttackSurfaceBillingStatisticsResponse setBody(GetAttackSurfaceBillingStatisticsResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAttackSurfaceBillingStatisticsResponseBody getBody() {
        return this.body;
    }

}
