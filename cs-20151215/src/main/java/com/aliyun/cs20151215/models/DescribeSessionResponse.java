// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cs20151215.models;

import com.aliyun.tea.*;

public class DescribeSessionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSessionResponseBody body;

    public static DescribeSessionResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSessionResponse self = new DescribeSessionResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSessionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSessionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSessionResponse setBody(DescribeSessionResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSessionResponseBody getBody() {
        return this.body;
    }

}
