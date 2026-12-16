// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListGitMergeRequestChangesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListGitMergeRequestChangesResponseBody body;

    public static ListGitMergeRequestChangesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListGitMergeRequestChangesResponse self = new ListGitMergeRequestChangesResponse();
        return TeaModel.build(map, self);
    }

    public ListGitMergeRequestChangesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListGitMergeRequestChangesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListGitMergeRequestChangesResponse setBody(ListGitMergeRequestChangesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListGitMergeRequestChangesResponseBody getBody() {
        return this.body;
    }

}
