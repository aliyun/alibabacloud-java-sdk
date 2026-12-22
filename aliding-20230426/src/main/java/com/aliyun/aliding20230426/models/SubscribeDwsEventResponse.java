// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aliding20230426.models;

import com.aliyun.tea.*;

public class SubscribeDwsEventResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubscribeDwsEventResponseBody body;

    public static SubscribeDwsEventResponse build(java.util.Map<String, ?> map) throws Exception {
        SubscribeDwsEventResponse self = new SubscribeDwsEventResponse();
        return TeaModel.build(map, self);
    }

    public SubscribeDwsEventResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubscribeDwsEventResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubscribeDwsEventResponse setBody(SubscribeDwsEventResponseBody body) {
        this.body = body;
        return this;
    }
    public SubscribeDwsEventResponseBody getBody() {
        return this.body;
    }

}
