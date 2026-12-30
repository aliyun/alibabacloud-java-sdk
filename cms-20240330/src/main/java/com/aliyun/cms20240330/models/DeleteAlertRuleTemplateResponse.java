// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteAlertRuleTemplateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteAlertRuleTemplateResponseBody body;

    public static DeleteAlertRuleTemplateResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteAlertRuleTemplateResponse self = new DeleteAlertRuleTemplateResponse();
        return TeaModel.build(map, self);
    }

    public DeleteAlertRuleTemplateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteAlertRuleTemplateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteAlertRuleTemplateResponse setBody(DeleteAlertRuleTemplateResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteAlertRuleTemplateResponseBody getBody() {
        return this.body;
    }

}
