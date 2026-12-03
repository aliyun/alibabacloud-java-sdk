// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeProtectionEntitiesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeProtectionEntitiesResponseBody body;

    public static DescribeProtectionEntitiesResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeProtectionEntitiesResponse self = new DescribeProtectionEntitiesResponse();
        return TeaModel.build(map, self);
    }

    public DescribeProtectionEntitiesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeProtectionEntitiesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeProtectionEntitiesResponse setBody(DescribeProtectionEntitiesResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeProtectionEntitiesResponseBody getBody() {
        return this.body;
    }

}
