// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetAlertRuleTemplateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAlertRuleTemplateResponseBody body;

    public static GetAlertRuleTemplateResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAlertRuleTemplateResponse self = new GetAlertRuleTemplateResponse();
        return TeaModel.build(map, self);
    }

    public GetAlertRuleTemplateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAlertRuleTemplateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAlertRuleTemplateResponse setBody(GetAlertRuleTemplateResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAlertRuleTemplateResponseBody getBody() {
        return this.body;
    }

}
