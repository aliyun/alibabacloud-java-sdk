// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BatchUpsertAppDatabaseRecordsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public BatchUpsertAppDatabaseRecordsResponseBody body;

    public static BatchUpsertAppDatabaseRecordsResponse build(java.util.Map<String, ?> map) throws Exception {
        BatchUpsertAppDatabaseRecordsResponse self = new BatchUpsertAppDatabaseRecordsResponse();
        return TeaModel.build(map, self);
    }

    public BatchUpsertAppDatabaseRecordsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public BatchUpsertAppDatabaseRecordsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public BatchUpsertAppDatabaseRecordsResponse setBody(BatchUpsertAppDatabaseRecordsResponseBody body) {
        this.body = body;
        return this;
    }
    public BatchUpsertAppDatabaseRecordsResponseBody getBody() {
        return this.body;
    }

}
