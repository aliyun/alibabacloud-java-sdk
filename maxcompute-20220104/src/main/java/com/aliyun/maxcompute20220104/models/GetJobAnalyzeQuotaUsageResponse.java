// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetJobAnalyzeQuotaUsageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetJobAnalyzeQuotaUsageResponseBody body;

    public static GetJobAnalyzeQuotaUsageResponse build(java.util.Map<String, ?> map) throws Exception {
        GetJobAnalyzeQuotaUsageResponse self = new GetJobAnalyzeQuotaUsageResponse();
        return TeaModel.build(map, self);
    }

    public GetJobAnalyzeQuotaUsageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetJobAnalyzeQuotaUsageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetJobAnalyzeQuotaUsageResponse setBody(GetJobAnalyzeQuotaUsageResponseBody body) {
        this.body = body;
        return this;
    }
    public GetJobAnalyzeQuotaUsageResponseBody getBody() {
        return this.body;
    }

}
