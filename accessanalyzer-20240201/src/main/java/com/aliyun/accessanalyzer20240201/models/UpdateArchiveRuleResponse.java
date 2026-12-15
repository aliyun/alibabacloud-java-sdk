// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class UpdateArchiveRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateArchiveRuleResponseBody body;

    public static UpdateArchiveRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateArchiveRuleResponse self = new UpdateArchiveRuleResponse();
        return TeaModel.build(map, self);
    }

    public UpdateArchiveRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateArchiveRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateArchiveRuleResponse setBody(UpdateArchiveRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateArchiveRuleResponseBody getBody() {
        return this.body;
    }

}
