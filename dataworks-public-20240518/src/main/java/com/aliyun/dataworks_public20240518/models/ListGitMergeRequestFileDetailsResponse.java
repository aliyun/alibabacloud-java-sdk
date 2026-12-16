// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListGitMergeRequestFileDetailsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListGitMergeRequestFileDetailsResponseBody body;

    public static ListGitMergeRequestFileDetailsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListGitMergeRequestFileDetailsResponse self = new ListGitMergeRequestFileDetailsResponse();
        return TeaModel.build(map, self);
    }

    public ListGitMergeRequestFileDetailsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListGitMergeRequestFileDetailsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListGitMergeRequestFileDetailsResponse setBody(ListGitMergeRequestFileDetailsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListGitMergeRequestFileDetailsResponseBody getBody() {
        return this.body;
    }

}
