// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetStorageSuggestionSummaryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetStorageSuggestionSummaryResponseBody body;

    public static GetStorageSuggestionSummaryResponse build(java.util.Map<String, ?> map) throws Exception {
        GetStorageSuggestionSummaryResponse self = new GetStorageSuggestionSummaryResponse();
        return TeaModel.build(map, self);
    }

    public GetStorageSuggestionSummaryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetStorageSuggestionSummaryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetStorageSuggestionSummaryResponse setBody(GetStorageSuggestionSummaryResponseBody body) {
        this.body = body;
        return this;
    }
    public GetStorageSuggestionSummaryResponseBody getBody() {
        return this.body;
    }

}
