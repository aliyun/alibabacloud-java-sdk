// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class DescribeCustomRoleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeCustomRoleResponseBody body;

    public static DescribeCustomRoleResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeCustomRoleResponse self = new DescribeCustomRoleResponse();
        return TeaModel.build(map, self);
    }

    public DescribeCustomRoleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeCustomRoleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeCustomRoleResponse setBody(DescribeCustomRoleResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeCustomRoleResponseBody getBody() {
        return this.body;
    }

}
