// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewayCachesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeGatewayCachesResponseBody body;

    public static DescribeGatewayCachesResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewayCachesResponse self = new DescribeGatewayCachesResponse();
        return TeaModel.build(map, self);
    }

    public DescribeGatewayCachesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeGatewayCachesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeGatewayCachesResponse setBody(DescribeGatewayCachesResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeGatewayCachesResponseBody getBody() {
        return this.body;
    }

}
