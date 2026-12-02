// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeProtectionGroupsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeProtectionGroupsResponseBody body;

    public static DescribeProtectionGroupsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeProtectionGroupsResponse self = new DescribeProtectionGroupsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeProtectionGroupsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeProtectionGroupsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeProtectionGroupsResponse setBody(DescribeProtectionGroupsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeProtectionGroupsResponseBody getBody() {
        return this.body;
    }

}
