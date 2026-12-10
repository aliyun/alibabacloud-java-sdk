// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeAuditDataFreshnessResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeAuditDataFreshnessResponseBody body;

    public static DescribeAuditDataFreshnessResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeAuditDataFreshnessResponse self = new DescribeAuditDataFreshnessResponse();
        return TeaModel.build(map, self);
    }

    public DescribeAuditDataFreshnessResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeAuditDataFreshnessResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeAuditDataFreshnessResponse setBody(DescribeAuditDataFreshnessResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeAuditDataFreshnessResponseBody getBody() {
        return this.body;
    }

}
