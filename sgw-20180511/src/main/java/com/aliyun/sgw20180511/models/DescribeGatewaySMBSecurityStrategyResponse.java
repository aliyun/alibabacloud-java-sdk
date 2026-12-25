// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewaySMBSecurityStrategyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeGatewaySMBSecurityStrategyResponseBody body;

    public static DescribeGatewaySMBSecurityStrategyResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewaySMBSecurityStrategyResponse self = new DescribeGatewaySMBSecurityStrategyResponse();
        return TeaModel.build(map, self);
    }

    public DescribeGatewaySMBSecurityStrategyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeGatewaySMBSecurityStrategyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeGatewaySMBSecurityStrategyResponse setBody(DescribeGatewaySMBSecurityStrategyResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeGatewaySMBSecurityStrategyResponseBody getBody() {
        return this.body;
    }

}
