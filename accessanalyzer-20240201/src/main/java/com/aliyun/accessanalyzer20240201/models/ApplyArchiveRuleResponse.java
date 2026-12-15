// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class ApplyArchiveRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ApplyArchiveRuleResponseBody body;

    public static ApplyArchiveRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        ApplyArchiveRuleResponse self = new ApplyArchiveRuleResponse();
        return TeaModel.build(map, self);
    }

    public ApplyArchiveRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ApplyArchiveRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ApplyArchiveRuleResponse setBody(ApplyArchiveRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public ApplyArchiveRuleResponseBody getBody() {
        return this.body;
    }

}
