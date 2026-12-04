// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoClusterSuggestionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAutoClusterSuggestionResponseBody body;

    public static ListAutoClusterSuggestionResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAutoClusterSuggestionResponse self = new ListAutoClusterSuggestionResponse();
        return TeaModel.build(map, self);
    }

    public ListAutoClusterSuggestionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAutoClusterSuggestionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAutoClusterSuggestionResponse setBody(ListAutoClusterSuggestionResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAutoClusterSuggestionResponseBody getBody() {
        return this.body;
    }

}
