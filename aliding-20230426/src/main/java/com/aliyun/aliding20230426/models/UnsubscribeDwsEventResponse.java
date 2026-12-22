// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aliding20230426.models;

import com.aliyun.tea.*;

public class UnsubscribeDwsEventResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UnsubscribeDwsEventResponseBody body;

    public static UnsubscribeDwsEventResponse build(java.util.Map<String, ?> map) throws Exception {
        UnsubscribeDwsEventResponse self = new UnsubscribeDwsEventResponse();
        return TeaModel.build(map, self);
    }

    public UnsubscribeDwsEventResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UnsubscribeDwsEventResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UnsubscribeDwsEventResponse setBody(UnsubscribeDwsEventResponseBody body) {
        this.body = body;
        return this;
    }
    public UnsubscribeDwsEventResponseBody getBody() {
        return this.body;
    }

}
