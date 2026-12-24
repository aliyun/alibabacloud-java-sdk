// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListRcaTasksResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListRcaTasksResponseBody body;

    public static ListRcaTasksResponse build(java.util.Map<String, ?> map) throws Exception {
        ListRcaTasksResponse self = new ListRcaTasksResponse();
        return TeaModel.build(map, self);
    }

    public ListRcaTasksResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListRcaTasksResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListRcaTasksResponse setBody(ListRcaTasksResponseBody body) {
        this.body = body;
        return this;
    }
    public ListRcaTasksResponseBody getBody() {
        return this.body;
    }

}
