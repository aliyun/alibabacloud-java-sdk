// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListPeriodicTasksResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListPeriodicTasksResponseBody body;

    public static ListPeriodicTasksResponse build(java.util.Map<String, ?> map) throws Exception {
        ListPeriodicTasksResponse self = new ListPeriodicTasksResponse();
        return TeaModel.build(map, self);
    }

    public ListPeriodicTasksResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListPeriodicTasksResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListPeriodicTasksResponse setBody(ListPeriodicTasksResponseBody body) {
        this.body = body;
        return this;
    }
    public ListPeriodicTasksResponseBody getBody() {
        return this.body;
    }

}
