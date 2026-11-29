// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetAuditConversionSourceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAuditConversionSourceResponseBody body;

    public static GetAuditConversionSourceResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAuditConversionSourceResponse self = new GetAuditConversionSourceResponse();
        return TeaModel.build(map, self);
    }

    public GetAuditConversionSourceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAuditConversionSourceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAuditConversionSourceResponse setBody(GetAuditConversionSourceResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAuditConversionSourceResponseBody getBody() {
        return this.body;
    }

}
