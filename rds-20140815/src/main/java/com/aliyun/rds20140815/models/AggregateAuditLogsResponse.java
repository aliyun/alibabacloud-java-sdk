// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class AggregateAuditLogsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AggregateAuditLogsResponseBody body;

    public static AggregateAuditLogsResponse build(java.util.Map<String, ?> map) throws Exception {
        AggregateAuditLogsResponse self = new AggregateAuditLogsResponse();
        return TeaModel.build(map, self);
    }

    public AggregateAuditLogsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AggregateAuditLogsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AggregateAuditLogsResponse setBody(AggregateAuditLogsResponseBody body) {
        this.body = body;
        return this;
    }
    public AggregateAuditLogsResponseBody getBody() {
        return this.body;
    }

}
