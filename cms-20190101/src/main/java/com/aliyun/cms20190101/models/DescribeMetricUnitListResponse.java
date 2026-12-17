// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeMetricUnitListResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeMetricUnitListResponseBody body;

    public static DescribeMetricUnitListResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeMetricUnitListResponse self = new DescribeMetricUnitListResponse();
        return TeaModel.build(map, self);
    }

    public DescribeMetricUnitListResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeMetricUnitListResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeMetricUnitListResponse setBody(DescribeMetricUnitListResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeMetricUnitListResponseBody getBody() {
        return this.body;
    }

}
