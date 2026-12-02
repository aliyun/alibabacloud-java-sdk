// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeZoneMappingsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeZoneMappingsResponseBody body;

    public static DescribeZoneMappingsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeZoneMappingsResponse self = new DescribeZoneMappingsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeZoneMappingsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeZoneMappingsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeZoneMappingsResponse setBody(DescribeZoneMappingsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeZoneMappingsResponseBody getBody() {
        return this.body;
    }

}
