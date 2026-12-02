// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeNetworkMappingsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeNetworkMappingsResponseBody body;

    public static DescribeNetworkMappingsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeNetworkMappingsResponse self = new DescribeNetworkMappingsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeNetworkMappingsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeNetworkMappingsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeNetworkMappingsResponse setBody(DescribeNetworkMappingsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeNetworkMappingsResponseBody getBody() {
        return this.body;
    }

}
