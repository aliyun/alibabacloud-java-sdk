// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class DeleteAppDatabaseRecordResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteAppDatabaseRecordResponseBody body;

    public static DeleteAppDatabaseRecordResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteAppDatabaseRecordResponse self = new DeleteAppDatabaseRecordResponse();
        return TeaModel.build(map, self);
    }

    public DeleteAppDatabaseRecordResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteAppDatabaseRecordResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteAppDatabaseRecordResponse setBody(DeleteAppDatabaseRecordResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteAppDatabaseRecordResponseBody getBody() {
        return this.body;
    }

}
