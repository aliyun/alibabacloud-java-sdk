// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeAuditStoragePriceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeAuditStoragePriceResponseBody body;

    public static DescribeAuditStoragePriceResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeAuditStoragePriceResponse self = new DescribeAuditStoragePriceResponse();
        return TeaModel.build(map, self);
    }

    public DescribeAuditStoragePriceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeAuditStoragePriceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeAuditStoragePriceResponse setBody(DescribeAuditStoragePriceResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeAuditStoragePriceResponseBody getBody() {
        return this.body;
    }

}
