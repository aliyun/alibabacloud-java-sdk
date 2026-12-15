// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class CreateArchiveRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateArchiveRuleResponseBody body;

    public static CreateArchiveRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateArchiveRuleResponse self = new CreateArchiveRuleResponse();
        return TeaModel.build(map, self);
    }

    public CreateArchiveRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateArchiveRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateArchiveRuleResponse setBody(CreateArchiveRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateArchiveRuleResponseBody getBody() {
        return this.body;
    }

}
