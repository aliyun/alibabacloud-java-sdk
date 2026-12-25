// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewaySMBClientsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeGatewaySMBClientsResponseBody body;

    public static DescribeGatewaySMBClientsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewaySMBClientsResponse self = new DescribeGatewaySMBClientsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeGatewaySMBClientsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeGatewaySMBClientsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeGatewaySMBClientsResponse setBody(DescribeGatewaySMBClientsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeGatewaySMBClientsResponseBody getBody() {
        return this.body;
    }

}
