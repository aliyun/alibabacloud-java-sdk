// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class TestModelProviderConnectionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TestModelProviderConnectionResponseBody body;

    public static TestModelProviderConnectionResponse build(java.util.Map<String, ?> map) throws Exception {
        TestModelProviderConnectionResponse self = new TestModelProviderConnectionResponse();
        return TeaModel.build(map, self);
    }

    public TestModelProviderConnectionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TestModelProviderConnectionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TestModelProviderConnectionResponse setBody(TestModelProviderConnectionResponseBody body) {
        this.body = body;
        return this;
    }
    public TestModelProviderConnectionResponseBody getBody() {
        return this.body;
    }

}
