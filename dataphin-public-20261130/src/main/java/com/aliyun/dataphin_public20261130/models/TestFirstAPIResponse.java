// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20261130.models;

import com.aliyun.tea.*;

public class TestFirstAPIResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TestFirstAPIResponseBody body;

    public static TestFirstAPIResponse build(java.util.Map<String, ?> map) throws Exception {
        TestFirstAPIResponse self = new TestFirstAPIResponse();
        return TeaModel.build(map, self);
    }

    public TestFirstAPIResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TestFirstAPIResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TestFirstAPIResponse setBody(TestFirstAPIResponseBody body) {
        this.body = body;
        return this;
    }
    public TestFirstAPIResponseBody getBody() {
        return this.body;
    }

}
