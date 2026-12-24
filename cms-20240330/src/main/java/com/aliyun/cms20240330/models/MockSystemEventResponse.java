// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class MockSystemEventResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public MockSystemEventResponseBody body;

    public static MockSystemEventResponse build(java.util.Map<String, ?> map) throws Exception {
        MockSystemEventResponse self = new MockSystemEventResponse();
        return TeaModel.build(map, self);
    }

    public MockSystemEventResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public MockSystemEventResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public MockSystemEventResponse setBody(MockSystemEventResponseBody body) {
        this.body = body;
        return this;
    }
    public MockSystemEventResponseBody getBody() {
        return this.body;
    }

}
