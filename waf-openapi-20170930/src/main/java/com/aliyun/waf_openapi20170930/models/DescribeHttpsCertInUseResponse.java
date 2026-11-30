// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class DescribeHttpsCertInUseResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeHttpsCertInUseResponseBody body;

    public static DescribeHttpsCertInUseResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeHttpsCertInUseResponse self = new DescribeHttpsCertInUseResponse();
        return TeaModel.build(map, self);
    }

    public DescribeHttpsCertInUseResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeHttpsCertInUseResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeHttpsCertInUseResponse setBody(DescribeHttpsCertInUseResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeHttpsCertInUseResponseBody getBody() {
        return this.body;
    }

}
