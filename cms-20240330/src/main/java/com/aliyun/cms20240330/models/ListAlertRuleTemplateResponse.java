// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertRuleTemplateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAlertRuleTemplateResponseBody body;

    public static ListAlertRuleTemplateResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAlertRuleTemplateResponse self = new ListAlertRuleTemplateResponse();
        return TeaModel.build(map, self);
    }

    public ListAlertRuleTemplateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAlertRuleTemplateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAlertRuleTemplateResponse setBody(ListAlertRuleTemplateResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAlertRuleTemplateResponseBody getBody() {
        return this.body;
    }

}
