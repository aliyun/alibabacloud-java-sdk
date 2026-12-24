// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ExportAlertRulesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ExportAlertRulesResponseBody body;

    public static ExportAlertRulesResponse build(java.util.Map<String, ?> map) throws Exception {
        ExportAlertRulesResponse self = new ExportAlertRulesResponse();
        return TeaModel.build(map, self);
    }

    public ExportAlertRulesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ExportAlertRulesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ExportAlertRulesResponse setBody(ExportAlertRulesResponseBody body) {
        this.body = body;
        return this;
    }
    public ExportAlertRulesResponseBody getBody() {
        return this.body;
    }

}
