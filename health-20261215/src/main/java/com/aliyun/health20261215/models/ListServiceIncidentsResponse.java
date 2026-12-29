// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListServiceIncidentsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListServiceIncidentsResponseBody body;

    public static ListServiceIncidentsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListServiceIncidentsResponse self = new ListServiceIncidentsResponse();
        return TeaModel.build(map, self);
    }

    public ListServiceIncidentsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListServiceIncidentsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListServiceIncidentsResponse setBody(ListServiceIncidentsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListServiceIncidentsResponseBody getBody() {
        return this.body;
    }

}
