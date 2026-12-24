// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeIntranetRegionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeIntranetRegionsResponseBody body;

    public static DescribeIntranetRegionsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeIntranetRegionsResponse self = new DescribeIntranetRegionsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeIntranetRegionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeIntranetRegionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeIntranetRegionsResponse setBody(DescribeIntranetRegionsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeIntranetRegionsResponseBody getBody() {
        return this.body;
    }

}
