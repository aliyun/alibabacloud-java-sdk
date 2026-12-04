// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListUsersInfoByProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListUsersInfoByProjectResponseBody body;

    public static ListUsersInfoByProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        ListUsersInfoByProjectResponse self = new ListUsersInfoByProjectResponse();
        return TeaModel.build(map, self);
    }

    public ListUsersInfoByProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListUsersInfoByProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListUsersInfoByProjectResponse setBody(ListUsersInfoByProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public ListUsersInfoByProjectResponseBody getBody() {
        return this.body;
    }

}
