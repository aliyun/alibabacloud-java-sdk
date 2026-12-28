// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ImportAlertRulesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ImportAlertRulesResponseBody body;

    public static ImportAlertRulesResponse build(java.util.Map<String, ?> map) throws Exception {
        ImportAlertRulesResponse self = new ImportAlertRulesResponse();
        return TeaModel.build(map, self);
    }

    public ImportAlertRulesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ImportAlertRulesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ImportAlertRulesResponse setBody(ImportAlertRulesResponseBody body) {
        this.body = body;
        return this;
    }
    public ImportAlertRulesResponseBody getBody() {
        return this.body;
    }

}
