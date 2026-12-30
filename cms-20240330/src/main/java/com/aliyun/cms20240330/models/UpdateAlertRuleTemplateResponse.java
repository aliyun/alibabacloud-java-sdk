// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateAlertRuleTemplateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateAlertRuleTemplateResponseBody body;

    public static UpdateAlertRuleTemplateResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertRuleTemplateResponse self = new UpdateAlertRuleTemplateResponse();
        return TeaModel.build(map, self);
    }

    public UpdateAlertRuleTemplateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateAlertRuleTemplateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateAlertRuleTemplateResponse setBody(UpdateAlertRuleTemplateResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateAlertRuleTemplateResponseBody getBody() {
        return this.body;
    }

}
