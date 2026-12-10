// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeAuditLogExportResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeAuditLogExportResponseBody body;

    public static DescribeAuditLogExportResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeAuditLogExportResponse self = new DescribeAuditLogExportResponse();
        return TeaModel.build(map, self);
    }

    public DescribeAuditLogExportResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeAuditLogExportResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeAuditLogExportResponse setBody(DescribeAuditLogExportResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeAuditLogExportResponseBody getBody() {
        return this.body;
    }

}
