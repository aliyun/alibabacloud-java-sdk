// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class DescribeFlussInstancesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeFlussInstancesResponseBody body;

    public static DescribeFlussInstancesResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeFlussInstancesResponse self = new DescribeFlussInstancesResponse();
        return TeaModel.build(map, self);
    }

    public DescribeFlussInstancesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeFlussInstancesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeFlussInstancesResponse setBody(DescribeFlussInstancesResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeFlussInstancesResponseBody getBody() {
        return this.body;
    }

}
