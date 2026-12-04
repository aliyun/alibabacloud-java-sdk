// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetStorageSuggestionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetStorageSuggestionResponseBody body;

    public static GetStorageSuggestionResponse build(java.util.Map<String, ?> map) throws Exception {
        GetStorageSuggestionResponse self = new GetStorageSuggestionResponse();
        return TeaModel.build(map, self);
    }

    public GetStorageSuggestionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetStorageSuggestionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetStorageSuggestionResponse setBody(GetStorageSuggestionResponseBody body) {
        this.body = body;
        return this;
    }
    public GetStorageSuggestionResponseBody getBody() {
        return this.body;
    }

}
