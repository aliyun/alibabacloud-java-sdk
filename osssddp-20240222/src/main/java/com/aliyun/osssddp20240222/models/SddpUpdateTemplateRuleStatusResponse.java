// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpUpdateTemplateRuleStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpUpdateTemplateRuleStatusResponseBody body;

    public static SddpUpdateTemplateRuleStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpUpdateTemplateRuleStatusResponse self = new SddpUpdateTemplateRuleStatusResponse();
        return TeaModel.build(map, self);
    }

    public SddpUpdateTemplateRuleStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpUpdateTemplateRuleStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpUpdateTemplateRuleStatusResponse setBody(SddpUpdateTemplateRuleStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpUpdateTemplateRuleStatusResponseBody getBody() {
        return this.body;
    }

}
