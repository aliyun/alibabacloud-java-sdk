// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateAlertRuleTemplateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateAlertRuleTemplateResponseBody body;

    public static CreateAlertRuleTemplateResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateAlertRuleTemplateResponse self = new CreateAlertRuleTemplateResponse();
        return TeaModel.build(map, self);
    }

    public CreateAlertRuleTemplateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateAlertRuleTemplateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateAlertRuleTemplateResponse setBody(CreateAlertRuleTemplateResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateAlertRuleTemplateResponseBody getBody() {
        return this.body;
    }

}
