// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListGitMergeRequestResultsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListGitMergeRequestResultsResponseBody body;

    public static ListGitMergeRequestResultsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListGitMergeRequestResultsResponse self = new ListGitMergeRequestResultsResponse();
        return TeaModel.build(map, self);
    }

    public ListGitMergeRequestResultsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListGitMergeRequestResultsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListGitMergeRequestResultsResponse setBody(ListGitMergeRequestResultsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListGitMergeRequestResultsResponseBody getBody() {
        return this.body;
    }

}
