// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aliding20230426.models;

import com.aliyun.tea.*;

public class ListDwsEventSubscriptionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListDwsEventSubscriptionsResponseBody body;

    public static ListDwsEventSubscriptionsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListDwsEventSubscriptionsResponse self = new ListDwsEventSubscriptionsResponse();
        return TeaModel.build(map, self);
    }

    public ListDwsEventSubscriptionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListDwsEventSubscriptionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListDwsEventSubscriptionsResponse setBody(ListDwsEventSubscriptionsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListDwsEventSubscriptionsResponseBody getBody() {
        return this.body;
    }

}
