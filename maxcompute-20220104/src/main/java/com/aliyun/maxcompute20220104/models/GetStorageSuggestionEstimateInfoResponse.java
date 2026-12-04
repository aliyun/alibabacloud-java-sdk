// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetStorageSuggestionEstimateInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetStorageSuggestionEstimateInfoResponseBody body;

    public static GetStorageSuggestionEstimateInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        GetStorageSuggestionEstimateInfoResponse self = new GetStorageSuggestionEstimateInfoResponse();
        return TeaModel.build(map, self);
    }

    public GetStorageSuggestionEstimateInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetStorageSuggestionEstimateInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetStorageSuggestionEstimateInfoResponse setBody(GetStorageSuggestionEstimateInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public GetStorageSuggestionEstimateInfoResponseBody getBody() {
        return this.body;
    }

}
