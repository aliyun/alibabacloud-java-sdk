// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class CreateAuditLogExportResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateAuditLogExportResponseBody body;

    public static CreateAuditLogExportResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateAuditLogExportResponse self = new CreateAuditLogExportResponse();
        return TeaModel.build(map, self);
    }

    public CreateAuditLogExportResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateAuditLogExportResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateAuditLogExportResponse setBody(CreateAuditLogExportResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateAuditLogExportResponseBody getBody() {
        return this.body;
    }

}
