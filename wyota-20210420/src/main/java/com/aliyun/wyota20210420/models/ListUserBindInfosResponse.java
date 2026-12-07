// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ListUserBindInfosResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListUserBindInfosResponseBody body;

    public static ListUserBindInfosResponse build(java.util.Map<String, ?> map) throws Exception {
        ListUserBindInfosResponse self = new ListUserBindInfosResponse();
        return TeaModel.build(map, self);
    }

    public ListUserBindInfosResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListUserBindInfosResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListUserBindInfosResponse setBody(ListUserBindInfosResponseBody body) {
        this.body = body;
        return this;
    }
    public ListUserBindInfosResponseBody getBody() {
        return this.body;
    }

}
