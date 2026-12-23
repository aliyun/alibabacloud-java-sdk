// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListAvailableBusinessActionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAvailableBusinessActionsResponseBody body;

    public static ListAvailableBusinessActionsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAvailableBusinessActionsResponse self = new ListAvailableBusinessActionsResponse();
        return TeaModel.build(map, self);
    }

    public ListAvailableBusinessActionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAvailableBusinessActionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAvailableBusinessActionsResponse setBody(ListAvailableBusinessActionsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAvailableBusinessActionsResponseBody getBody() {
        return this.body;
    }

}
