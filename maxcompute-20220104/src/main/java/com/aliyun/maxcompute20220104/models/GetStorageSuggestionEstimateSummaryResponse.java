// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetStorageSuggestionEstimateSummaryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetStorageSuggestionEstimateSummaryResponseBody body;

    public static GetStorageSuggestionEstimateSummaryResponse build(java.util.Map<String, ?> map) throws Exception {
        GetStorageSuggestionEstimateSummaryResponse self = new GetStorageSuggestionEstimateSummaryResponse();
        return TeaModel.build(map, self);
    }

    public GetStorageSuggestionEstimateSummaryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetStorageSuggestionEstimateSummaryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetStorageSuggestionEstimateSummaryResponse setBody(GetStorageSuggestionEstimateSummaryResponseBody body) {
        this.body = body;
        return this;
    }
    public GetStorageSuggestionEstimateSummaryResponseBody getBody() {
        return this.body;
    }

}
