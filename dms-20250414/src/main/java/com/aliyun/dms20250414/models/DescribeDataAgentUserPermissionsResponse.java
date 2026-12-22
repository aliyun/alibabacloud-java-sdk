// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms20250414.models;

import com.aliyun.tea.*;

public class DescribeDataAgentUserPermissionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeDataAgentUserPermissionsResponseBody body;

    public static DescribeDataAgentUserPermissionsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeDataAgentUserPermissionsResponse self = new DescribeDataAgentUserPermissionsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeDataAgentUserPermissionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeDataAgentUserPermissionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeDataAgentUserPermissionsResponse setBody(DescribeDataAgentUserPermissionsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeDataAgentUserPermissionsResponseBody getBody() {
        return this.body;
    }

}
