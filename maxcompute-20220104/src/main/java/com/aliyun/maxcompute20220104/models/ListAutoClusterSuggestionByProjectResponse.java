// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoClusterSuggestionByProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAutoClusterSuggestionByProjectResponseBody body;

    public static ListAutoClusterSuggestionByProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAutoClusterSuggestionByProjectResponse self = new ListAutoClusterSuggestionByProjectResponse();
        return TeaModel.build(map, self);
    }

    public ListAutoClusterSuggestionByProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAutoClusterSuggestionByProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAutoClusterSuggestionByProjectResponse setBody(ListAutoClusterSuggestionByProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAutoClusterSuggestionByProjectResponseBody getBody() {
        return this.body;
    }

}
