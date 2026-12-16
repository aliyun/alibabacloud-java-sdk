// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetAppDatabaseRecordResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAppDatabaseRecordResponseBody body;

    public static GetAppDatabaseRecordResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAppDatabaseRecordResponse self = new GetAppDatabaseRecordResponse();
        return TeaModel.build(map, self);
    }

    public GetAppDatabaseRecordResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAppDatabaseRecordResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAppDatabaseRecordResponse setBody(GetAppDatabaseRecordResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAppDatabaseRecordResponseBody getBody() {
        return this.body;
    }

}
