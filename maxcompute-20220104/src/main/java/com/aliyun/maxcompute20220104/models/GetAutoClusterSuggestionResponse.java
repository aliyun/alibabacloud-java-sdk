// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterSuggestionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAutoClusterSuggestionResponseBody body;

    public static GetAutoClusterSuggestionResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAutoClusterSuggestionResponse self = new GetAutoClusterSuggestionResponse();
        return TeaModel.build(map, self);
    }

    public GetAutoClusterSuggestionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAutoClusterSuggestionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAutoClusterSuggestionResponse setBody(GetAutoClusterSuggestionResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAutoClusterSuggestionResponseBody getBody() {
        return this.body;
    }

}
