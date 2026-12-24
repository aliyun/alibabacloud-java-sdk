// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertRuleTemplatesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAlertRuleTemplatesResponseBody body;

    public static ListAlertRuleTemplatesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAlertRuleTemplatesResponse self = new ListAlertRuleTemplatesResponse();
        return TeaModel.build(map, self);
    }

    public ListAlertRuleTemplatesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAlertRuleTemplatesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAlertRuleTemplatesResponse setBody(ListAlertRuleTemplatesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAlertRuleTemplatesResponseBody getBody() {
        return this.body;
    }

}
