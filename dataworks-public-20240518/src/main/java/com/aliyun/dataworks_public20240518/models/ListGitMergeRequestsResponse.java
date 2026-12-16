// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListGitMergeRequestsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListGitMergeRequestsResponseBody body;

    public static ListGitMergeRequestsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListGitMergeRequestsResponse self = new ListGitMergeRequestsResponse();
        return TeaModel.build(map, self);
    }

    public ListGitMergeRequestsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListGitMergeRequestsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListGitMergeRequestsResponse setBody(ListGitMergeRequestsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListGitMergeRequestsResponseBody getBody() {
        return this.body;
    }

}
