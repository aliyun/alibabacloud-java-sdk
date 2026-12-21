// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ListEmbodiedOperatorTasksResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListEmbodiedOperatorTasksResponseBody body;

    public static ListEmbodiedOperatorTasksResponse build(java.util.Map<String, ?> map) throws Exception {
        ListEmbodiedOperatorTasksResponse self = new ListEmbodiedOperatorTasksResponse();
        return TeaModel.build(map, self);
    }

    public ListEmbodiedOperatorTasksResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListEmbodiedOperatorTasksResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListEmbodiedOperatorTasksResponse setBody(ListEmbodiedOperatorTasksResponseBody body) {
        this.body = body;
        return this;
    }
    public ListEmbodiedOperatorTasksResponseBody getBody() {
        return this.body;
    }

}
