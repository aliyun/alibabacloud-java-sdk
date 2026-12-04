// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetStorageSuggestionByProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetStorageSuggestionByProjectResponseBody body;

    public static GetStorageSuggestionByProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        GetStorageSuggestionByProjectResponse self = new GetStorageSuggestionByProjectResponse();
        return TeaModel.build(map, self);
    }

    public GetStorageSuggestionByProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetStorageSuggestionByProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetStorageSuggestionByProjectResponse setBody(GetStorageSuggestionByProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public GetStorageSuggestionByProjectResponseBody getBody() {
        return this.body;
    }

}
