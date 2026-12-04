// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoMvByProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAutoMvByProjectResponseBody body;

    public static ListAutoMvByProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAutoMvByProjectResponse self = new ListAutoMvByProjectResponse();
        return TeaModel.build(map, self);
    }

    public ListAutoMvByProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAutoMvByProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAutoMvByProjectResponse setBody(ListAutoMvByProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAutoMvByProjectResponseBody getBody() {
        return this.body;
    }

}
