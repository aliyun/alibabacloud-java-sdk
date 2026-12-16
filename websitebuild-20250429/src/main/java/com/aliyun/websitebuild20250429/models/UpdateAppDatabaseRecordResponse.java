// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class UpdateAppDatabaseRecordResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateAppDatabaseRecordResponseBody body;

    public static UpdateAppDatabaseRecordResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateAppDatabaseRecordResponse self = new UpdateAppDatabaseRecordResponse();
        return TeaModel.build(map, self);
    }

    public UpdateAppDatabaseRecordResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateAppDatabaseRecordResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateAppDatabaseRecordResponse setBody(UpdateAppDatabaseRecordResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateAppDatabaseRecordResponseBody getBody() {
        return this.body;
    }

}
