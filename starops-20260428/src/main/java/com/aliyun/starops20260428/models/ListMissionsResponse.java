// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class ListMissionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListMissionsResponseBody body;

    public static ListMissionsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListMissionsResponse self = new ListMissionsResponse();
        return TeaModel.build(map, self);
    }

    public ListMissionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListMissionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListMissionsResponse setBody(ListMissionsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListMissionsResponseBody getBody() {
        return this.body;
    }

}
