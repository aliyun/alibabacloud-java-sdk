// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class DescribeInboundEndpointsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeInboundEndpointsResponseBody body;

    public static DescribeInboundEndpointsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeInboundEndpointsResponse self = new DescribeInboundEndpointsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeInboundEndpointsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeInboundEndpointsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeInboundEndpointsResponse setBody(DescribeInboundEndpointsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeInboundEndpointsResponseBody getBody() {
        return this.body;
    }

}
