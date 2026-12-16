// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class QueryAppDatabaseRecordsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public QueryAppDatabaseRecordsResponseBody body;

    public static QueryAppDatabaseRecordsResponse build(java.util.Map<String, ?> map) throws Exception {
        QueryAppDatabaseRecordsResponse self = new QueryAppDatabaseRecordsResponse();
        return TeaModel.build(map, self);
    }

    public QueryAppDatabaseRecordsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public QueryAppDatabaseRecordsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public QueryAppDatabaseRecordsResponse setBody(QueryAppDatabaseRecordsResponseBody body) {
        this.body = body;
        return this;
    }
    public QueryAppDatabaseRecordsResponseBody getBody() {
        return this.body;
    }

}
