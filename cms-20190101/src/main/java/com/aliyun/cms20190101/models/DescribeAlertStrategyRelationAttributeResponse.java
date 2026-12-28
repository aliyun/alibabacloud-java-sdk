// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeAlertStrategyRelationAttributeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeAlertStrategyRelationAttributeResponseBody body;

    public static DescribeAlertStrategyRelationAttributeResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeAlertStrategyRelationAttributeResponse self = new DescribeAlertStrategyRelationAttributeResponse();
        return TeaModel.build(map, self);
    }

    public DescribeAlertStrategyRelationAttributeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeAlertStrategyRelationAttributeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeAlertStrategyRelationAttributeResponse setBody(DescribeAlertStrategyRelationAttributeResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeAlertStrategyRelationAttributeResponseBody getBody() {
        return this.body;
    }

}
