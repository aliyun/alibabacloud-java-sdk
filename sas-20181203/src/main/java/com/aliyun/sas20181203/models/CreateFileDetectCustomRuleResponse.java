// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateFileDetectCustomRuleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateFileDetectCustomRuleResponseBody body;

    public static CreateFileDetectCustomRuleResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateFileDetectCustomRuleResponse self = new CreateFileDetectCustomRuleResponse();
        return TeaModel.build(map, self);
    }

    public CreateFileDetectCustomRuleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateFileDetectCustomRuleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateFileDetectCustomRuleResponse setBody(CreateFileDetectCustomRuleResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateFileDetectCustomRuleResponseBody getBody() {
        return this.body;
    }

}
