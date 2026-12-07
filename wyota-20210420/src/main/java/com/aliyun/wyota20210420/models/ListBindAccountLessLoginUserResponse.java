// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ListBindAccountLessLoginUserResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListBindAccountLessLoginUserResponseBody body;

    public static ListBindAccountLessLoginUserResponse build(java.util.Map<String, ?> map) throws Exception {
        ListBindAccountLessLoginUserResponse self = new ListBindAccountLessLoginUserResponse();
        return TeaModel.build(map, self);
    }

    public ListBindAccountLessLoginUserResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListBindAccountLessLoginUserResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListBindAccountLessLoginUserResponse setBody(ListBindAccountLessLoginUserResponseBody body) {
        this.body = body;
        return this;
    }
    public ListBindAccountLessLoginUserResponseBody getBody() {
        return this.body;
    }

}
