// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ApplyAlertRuleTemplateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ApplyAlertRuleTemplateResponseBody body;

    public static ApplyAlertRuleTemplateResponse build(java.util.Map<String, ?> map) throws Exception {
        ApplyAlertRuleTemplateResponse self = new ApplyAlertRuleTemplateResponse();
        return TeaModel.build(map, self);
    }

    public ApplyAlertRuleTemplateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ApplyAlertRuleTemplateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ApplyAlertRuleTemplateResponse setBody(ApplyAlertRuleTemplateResponseBody body) {
        this.body = body;
        return this;
    }
    public ApplyAlertRuleTemplateResponseBody getBody() {
        return this.body;
    }

}
