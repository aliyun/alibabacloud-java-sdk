// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class QueryAuditLogsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public QueryAuditLogsResponseBody body;

    public static QueryAuditLogsResponse build(java.util.Map<String, ?> map) throws Exception {
        QueryAuditLogsResponse self = new QueryAuditLogsResponse();
        return TeaModel.build(map, self);
    }

    public QueryAuditLogsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public QueryAuditLogsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public QueryAuditLogsResponse setBody(QueryAuditLogsResponseBody body) {
        this.body = body;
        return this;
    }
    public QueryAuditLogsResponseBody getBody() {
        return this.body;
    }

}
