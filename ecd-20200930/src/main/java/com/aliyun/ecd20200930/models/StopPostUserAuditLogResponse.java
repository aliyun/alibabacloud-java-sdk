// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class StopPostUserAuditLogResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public StopPostUserAuditLogResponseBody body;

    public static StopPostUserAuditLogResponse build(java.util.Map<String, ?> map) throws Exception {
        StopPostUserAuditLogResponse self = new StopPostUserAuditLogResponse();
        return TeaModel.build(map, self);
    }

    public StopPostUserAuditLogResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public StopPostUserAuditLogResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public StopPostUserAuditLogResponse setBody(StopPostUserAuditLogResponseBody body) {
        this.body = body;
        return this;
    }
    public StopPostUserAuditLogResponseBody getBody() {
        return this.body;
    }

}
