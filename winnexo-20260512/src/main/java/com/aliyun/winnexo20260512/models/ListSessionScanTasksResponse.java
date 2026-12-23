// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListSessionScanTasksResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListSessionScanTasksResponseBody body;

    public static ListSessionScanTasksResponse build(java.util.Map<String, ?> map) throws Exception {
        ListSessionScanTasksResponse self = new ListSessionScanTasksResponse();
        return TeaModel.build(map, self);
    }

    public ListSessionScanTasksResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListSessionScanTasksResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListSessionScanTasksResponse setBody(ListSessionScanTasksResponseBody body) {
        this.body = body;
        return this;
    }
    public ListSessionScanTasksResponseBody getBody() {
        return this.body;
    }

}
