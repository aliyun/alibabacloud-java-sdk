// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnqueueCustomEventResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EnqueueCustomEventResponseBody body;

    public static EnqueueCustomEventResponse build(java.util.Map<String, ?> map) throws Exception {
        EnqueueCustomEventResponse self = new EnqueueCustomEventResponse();
        return TeaModel.build(map, self);
    }

    public EnqueueCustomEventResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EnqueueCustomEventResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EnqueueCustomEventResponse setBody(EnqueueCustomEventResponseBody body) {
        this.body = body;
        return this;
    }
    public EnqueueCustomEventResponseBody getBody() {
        return this.body;
    }

}
