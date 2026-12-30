// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class SetPayAsYouGoQuotaRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SetPayAsYouGoQuotaRuleResponseBody body;

    public static SetPayAsYouGoQuotaRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        SetPayAsYouGoQuotaRuleResponse self = new SetPayAsYouGoQuotaRuleResponse();
        return TeaModel.build(map, self);
    }

    public SetPayAsYouGoQuotaRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SetPayAsYouGoQuotaRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SetPayAsYouGoQuotaRuleResponse setBody(SetPayAsYouGoQuotaRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public SetPayAsYouGoQuotaRuleResponseBody getBody() {
        return this.body;
    }

}
