// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoMvProjectsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAutoMvProjectsResponseBody body;

    public static ListAutoMvProjectsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAutoMvProjectsResponse self = new ListAutoMvProjectsResponse();
        return TeaModel.build(map, self);
    }

    public ListAutoMvProjectsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAutoMvProjectsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAutoMvProjectsResponse setBody(ListAutoMvProjectsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAutoMvProjectsResponseBody getBody() {
        return this.body;
    }

}
