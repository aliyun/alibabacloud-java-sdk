// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class DescribePackageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribePackageResponseBody body;

    public static DescribePackageResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribePackageResponse self = new DescribePackageResponse();
        return TeaModel.build(map, self);
    }

    public DescribePackageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribePackageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribePackageResponse setBody(DescribePackageResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribePackageResponseBody getBody() {
        return this.body;
    }

}
