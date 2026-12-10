// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class ModifyIntelligentAuditResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyIntelligentAuditResponseBody body;

    public static ModifyIntelligentAuditResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyIntelligentAuditResponse self = new ModifyIntelligentAuditResponse();
        return TeaModel.build(map, self);
    }

    public ModifyIntelligentAuditResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyIntelligentAuditResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyIntelligentAuditResponse setBody(ModifyIntelligentAuditResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyIntelligentAuditResponseBody getBody() {
        return this.body;
    }

}
