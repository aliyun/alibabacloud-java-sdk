// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class DeleteArchiveRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteArchiveRuleResponseBody body;

    public static DeleteArchiveRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteArchiveRuleResponse self = new DeleteArchiveRuleResponse();
        return TeaModel.build(map, self);
    }

    public DeleteArchiveRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteArchiveRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteArchiveRuleResponse setBody(DeleteArchiveRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteArchiveRuleResponseBody getBody() {
        return this.body;
    }

}
