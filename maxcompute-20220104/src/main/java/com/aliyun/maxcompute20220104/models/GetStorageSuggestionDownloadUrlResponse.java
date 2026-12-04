// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetStorageSuggestionDownloadUrlResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetStorageSuggestionDownloadUrlResponseBody body;

    public static GetStorageSuggestionDownloadUrlResponse build(java.util.Map<String, ?> map) throws Exception {
        GetStorageSuggestionDownloadUrlResponse self = new GetStorageSuggestionDownloadUrlResponse();
        return TeaModel.build(map, self);
    }

    public GetStorageSuggestionDownloadUrlResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetStorageSuggestionDownloadUrlResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetStorageSuggestionDownloadUrlResponse setBody(GetStorageSuggestionDownloadUrlResponseBody body) {
        this.body = body;
        return this;
    }
    public GetStorageSuggestionDownloadUrlResponseBody getBody() {
        return this.body;
    }

}
