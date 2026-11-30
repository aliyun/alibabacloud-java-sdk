// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class DescribeQpsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeQpsResponseBody body;

    public static DescribeQpsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeQpsResponse self = new DescribeQpsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeQpsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeQpsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeQpsResponse setBody(DescribeQpsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeQpsResponseBody getBody() {
        return this.body;
    }

}
