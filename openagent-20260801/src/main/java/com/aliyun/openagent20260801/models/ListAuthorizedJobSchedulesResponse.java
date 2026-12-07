// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class ListAuthorizedJobSchedulesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAuthorizedJobSchedulesResponseBody body;

    public static ListAuthorizedJobSchedulesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAuthorizedJobSchedulesResponse self = new ListAuthorizedJobSchedulesResponse();
        return TeaModel.build(map, self);
    }

    public ListAuthorizedJobSchedulesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAuthorizedJobSchedulesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAuthorizedJobSchedulesResponse setBody(ListAuthorizedJobSchedulesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAuthorizedJobSchedulesResponseBody getBody() {
        return this.body;
    }

}
