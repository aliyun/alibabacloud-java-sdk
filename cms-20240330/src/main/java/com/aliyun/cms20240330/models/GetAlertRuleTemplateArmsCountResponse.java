// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetAlertRuleTemplateArmsCountResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAlertRuleTemplateArmsCountResponseBody body;

    public static GetAlertRuleTemplateArmsCountResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAlertRuleTemplateArmsCountResponse self = new GetAlertRuleTemplateArmsCountResponse();
        return TeaModel.build(map, self);
    }

    public GetAlertRuleTemplateArmsCountResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAlertRuleTemplateArmsCountResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAlertRuleTemplateArmsCountResponse setBody(GetAlertRuleTemplateArmsCountResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAlertRuleTemplateArmsCountResponseBody getBody() {
        return this.body;
    }

}
