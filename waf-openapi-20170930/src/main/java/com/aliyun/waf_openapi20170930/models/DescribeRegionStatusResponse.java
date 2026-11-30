// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class DescribeRegionStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeRegionStatusResponseBody body;

    public static DescribeRegionStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeRegionStatusResponse self = new DescribeRegionStatusResponse();
        return TeaModel.build(map, self);
    }

    public DescribeRegionStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeRegionStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeRegionStatusResponse setBody(DescribeRegionStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeRegionStatusResponseBody getBody() {
        return this.body;
    }

}
