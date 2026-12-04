// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetEcsQuotaUsageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetEcsQuotaUsageResponseBody body;

    public static GetEcsQuotaUsageResponse build(java.util.Map<String, ?> map) throws Exception {
        GetEcsQuotaUsageResponse self = new GetEcsQuotaUsageResponse();
        return TeaModel.build(map, self);
    }

    public GetEcsQuotaUsageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetEcsQuotaUsageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetEcsQuotaUsageResponse setBody(GetEcsQuotaUsageResponseBody body) {
        this.body = body;
        return this;
    }
    public GetEcsQuotaUsageResponseBody getBody() {
        return this.body;
    }

}
