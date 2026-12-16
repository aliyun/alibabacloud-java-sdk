// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class CreateAppDatabaseRecordResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateAppDatabaseRecordResponseBody body;

    public static CreateAppDatabaseRecordResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateAppDatabaseRecordResponse self = new CreateAppDatabaseRecordResponse();
        return TeaModel.build(map, self);
    }

    public CreateAppDatabaseRecordResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateAppDatabaseRecordResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateAppDatabaseRecordResponse setBody(CreateAppDatabaseRecordResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateAppDatabaseRecordResponseBody getBody() {
        return this.body;
    }

}
