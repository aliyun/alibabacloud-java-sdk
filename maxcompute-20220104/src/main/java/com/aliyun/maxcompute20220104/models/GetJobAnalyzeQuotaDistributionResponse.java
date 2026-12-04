// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetJobAnalyzeQuotaDistributionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetJobAnalyzeQuotaDistributionResponseBody body;

    public static GetJobAnalyzeQuotaDistributionResponse build(java.util.Map<String, ?> map) throws Exception {
        GetJobAnalyzeQuotaDistributionResponse self = new GetJobAnalyzeQuotaDistributionResponse();
        return TeaModel.build(map, self);
    }

    public GetJobAnalyzeQuotaDistributionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetJobAnalyzeQuotaDistributionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetJobAnalyzeQuotaDistributionResponse setBody(GetJobAnalyzeQuotaDistributionResponseBody body) {
        this.body = body;
        return this;
    }
    public GetJobAnalyzeQuotaDistributionResponseBody getBody() {
        return this.body;
    }

}
