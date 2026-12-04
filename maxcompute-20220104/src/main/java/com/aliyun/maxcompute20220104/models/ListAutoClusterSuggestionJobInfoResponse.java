// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoClusterSuggestionJobInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAutoClusterSuggestionJobInfoResponseBody body;

    public static ListAutoClusterSuggestionJobInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAutoClusterSuggestionJobInfoResponse self = new ListAutoClusterSuggestionJobInfoResponse();
        return TeaModel.build(map, self);
    }

    public ListAutoClusterSuggestionJobInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAutoClusterSuggestionJobInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAutoClusterSuggestionJobInfoResponse setBody(ListAutoClusterSuggestionJobInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAutoClusterSuggestionJobInfoResponseBody getBody() {
        return this.body;
    }

}
