// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class DescribeUserSlsProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeUserSlsProjectResponseBody body;

    public static DescribeUserSlsProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeUserSlsProjectResponse self = new DescribeUserSlsProjectResponse();
        return TeaModel.build(map, self);
    }

    public DescribeUserSlsProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeUserSlsProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeUserSlsProjectResponse setBody(DescribeUserSlsProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeUserSlsProjectResponseBody getBody() {
        return this.body;
    }

}
