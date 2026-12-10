// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeAuditStorageUsageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeAuditStorageUsageResponseBody body;

    public static DescribeAuditStorageUsageResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeAuditStorageUsageResponse self = new DescribeAuditStorageUsageResponse();
        return TeaModel.build(map, self);
    }

    public DescribeAuditStorageUsageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeAuditStorageUsageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeAuditStorageUsageResponse setBody(DescribeAuditStorageUsageResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeAuditStorageUsageResponseBody getBody() {
        return this.body;
    }

}
