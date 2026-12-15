// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetArchiveRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetArchiveRuleResponseBody body;

    public static GetArchiveRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        GetArchiveRuleResponse self = new GetArchiveRuleResponse();
        return TeaModel.build(map, self);
    }

    public GetArchiveRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetArchiveRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetArchiveRuleResponse setBody(GetArchiveRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public GetArchiveRuleResponseBody getBody() {
        return this.body;
    }

}
