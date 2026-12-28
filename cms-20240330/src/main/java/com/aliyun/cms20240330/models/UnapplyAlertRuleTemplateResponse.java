// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UnapplyAlertRuleTemplateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UnapplyAlertRuleTemplateResponseBody body;

    public static UnapplyAlertRuleTemplateResponse build(java.util.Map<String, ?> map) throws Exception {
        UnapplyAlertRuleTemplateResponse self = new UnapplyAlertRuleTemplateResponse();
        return TeaModel.build(map, self);
    }

    public UnapplyAlertRuleTemplateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UnapplyAlertRuleTemplateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UnapplyAlertRuleTemplateResponse setBody(UnapplyAlertRuleTemplateResponseBody body) {
        this.body = body;
        return this;
    }
    public UnapplyAlertRuleTemplateResponseBody getBody() {
        return this.body;
    }

}
