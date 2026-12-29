// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListIncidentProgressResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListIncidentProgressResponseBody body;

    public static ListIncidentProgressResponse build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentProgressResponse self = new ListIncidentProgressResponse();
        return TeaModel.build(map, self);
    }

    public ListIncidentProgressResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListIncidentProgressResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListIncidentProgressResponse setBody(ListIncidentProgressResponseBody body) {
        this.body = body;
        return this;
    }
    public ListIncidentProgressResponseBody getBody() {
        return this.body;
    }

}
