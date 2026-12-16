// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class AggregateAppDatabaseRecordsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AggregateAppDatabaseRecordsResponseBody body;

    public static AggregateAppDatabaseRecordsResponse build(java.util.Map<String, ?> map) throws Exception {
        AggregateAppDatabaseRecordsResponse self = new AggregateAppDatabaseRecordsResponse();
        return TeaModel.build(map, self);
    }

    public AggregateAppDatabaseRecordsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AggregateAppDatabaseRecordsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AggregateAppDatabaseRecordsResponse setBody(AggregateAppDatabaseRecordsResponseBody body) {
        this.body = body;
        return this;
    }
    public AggregateAppDatabaseRecordsResponseBody getBody() {
        return this.body;
    }

}
