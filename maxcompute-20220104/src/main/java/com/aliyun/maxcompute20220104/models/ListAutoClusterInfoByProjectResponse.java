// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoClusterInfoByProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAutoClusterInfoByProjectResponseBody body;

    public static ListAutoClusterInfoByProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAutoClusterInfoByProjectResponse self = new ListAutoClusterInfoByProjectResponse();
        return TeaModel.build(map, self);
    }

    public ListAutoClusterInfoByProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAutoClusterInfoByProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAutoClusterInfoByProjectResponse setBody(ListAutoClusterInfoByProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAutoClusterInfoByProjectResponseBody getBody() {
        return this.body;
    }

}
