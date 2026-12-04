// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryRCSUpRecordsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public QueryRCSUpRecordsResponseBody body;

    public static QueryRCSUpRecordsResponse build(java.util.Map<String, ?> map) throws Exception {
        QueryRCSUpRecordsResponse self = new QueryRCSUpRecordsResponse();
        return TeaModel.build(map, self);
    }

    public QueryRCSUpRecordsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public QueryRCSUpRecordsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public QueryRCSUpRecordsResponse setBody(QueryRCSUpRecordsResponseBody body) {
        this.body = body;
        return this;
    }
    public QueryRCSUpRecordsResponseBody getBody() {
        return this.body;
    }

}
