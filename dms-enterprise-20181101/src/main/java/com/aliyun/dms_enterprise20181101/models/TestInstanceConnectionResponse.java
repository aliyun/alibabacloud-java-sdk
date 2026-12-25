// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class TestInstanceConnectionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TestInstanceConnectionResponseBody body;

    public static TestInstanceConnectionResponse build(java.util.Map<String, ?> map) throws Exception {
        TestInstanceConnectionResponse self = new TestInstanceConnectionResponse();
        return TeaModel.build(map, self);
    }

    public TestInstanceConnectionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TestInstanceConnectionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TestInstanceConnectionResponse setBody(TestInstanceConnectionResponseBody body) {
        this.body = body;
        return this;
    }
    public TestInstanceConnectionResponseBody getBody() {
        return this.body;
    }

}
