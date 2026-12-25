// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20211001.models;

import com.aliyun.tea.*;

public class DescribeLogAutoScalePolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeLogAutoScalePolicyResponseBody body;

    public static DescribeLogAutoScalePolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeLogAutoScalePolicyResponse self = new DescribeLogAutoScalePolicyResponse();
        return TeaModel.build(map, self);
    }

    public DescribeLogAutoScalePolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeLogAutoScalePolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeLogAutoScalePolicyResponse setBody(DescribeLogAutoScalePolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeLogAutoScalePolicyResponseBody getBody() {
        return this.body;
    }

}
