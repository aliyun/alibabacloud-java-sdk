// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class DescribeUserOssPathResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeUserOssPathResponseBody body;

    public static DescribeUserOssPathResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeUserOssPathResponse self = new DescribeUserOssPathResponse();
        return TeaModel.build(map, self);
    }

    public DescribeUserOssPathResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeUserOssPathResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeUserOssPathResponse setBody(DescribeUserOssPathResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeUserOssPathResponseBody getBody() {
        return this.body;
    }

}
