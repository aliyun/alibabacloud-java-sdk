// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dts20200101.models;

import com.aliyun.tea.*;

public class DescribeJobPerformanceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeJobPerformanceResponseBody body;

    public static DescribeJobPerformanceResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeJobPerformanceResponse self = new DescribeJobPerformanceResponse();
        return TeaModel.build(map, self);
    }

    public DescribeJobPerformanceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeJobPerformanceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeJobPerformanceResponse setBody(DescribeJobPerformanceResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeJobPerformanceResponseBody getBody() {
        return this.body;
    }

}
