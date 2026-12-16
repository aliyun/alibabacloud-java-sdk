// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BatchUpdateAppDatabaseRecordsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public BatchUpdateAppDatabaseRecordsResponseBody body;

    public static BatchUpdateAppDatabaseRecordsResponse build(java.util.Map<String, ?> map) throws Exception {
        BatchUpdateAppDatabaseRecordsResponse self = new BatchUpdateAppDatabaseRecordsResponse();
        return TeaModel.build(map, self);
    }

    public BatchUpdateAppDatabaseRecordsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public BatchUpdateAppDatabaseRecordsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public BatchUpdateAppDatabaseRecordsResponse setBody(BatchUpdateAppDatabaseRecordsResponseBody body) {
        this.body = body;
        return this;
    }
    public BatchUpdateAppDatabaseRecordsResponseBody getBody() {
        return this.body;
    }

}
