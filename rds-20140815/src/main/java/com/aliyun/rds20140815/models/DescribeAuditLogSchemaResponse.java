// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeAuditLogSchemaResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeAuditLogSchemaResponseBody body;

    public static DescribeAuditLogSchemaResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeAuditLogSchemaResponse self = new DescribeAuditLogSchemaResponse();
        return TeaModel.build(map, self);
    }

    public DescribeAuditLogSchemaResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeAuditLogSchemaResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeAuditLogSchemaResponse setBody(DescribeAuditLogSchemaResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeAuditLogSchemaResponseBody getBody() {
        return this.body;
    }

}
