// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetStorageSuggestionSummaryByProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetStorageSuggestionSummaryByProjectResponseBody body;

    public static GetStorageSuggestionSummaryByProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        GetStorageSuggestionSummaryByProjectResponse self = new GetStorageSuggestionSummaryByProjectResponse();
        return TeaModel.build(map, self);
    }

    public GetStorageSuggestionSummaryByProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetStorageSuggestionSummaryByProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetStorageSuggestionSummaryByProjectResponse setBody(GetStorageSuggestionSummaryByProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public GetStorageSuggestionSummaryByProjectResponseBody getBody() {
        return this.body;
    }

}
