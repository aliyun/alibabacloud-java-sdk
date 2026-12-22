// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateCompositeBizConditionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateCompositeBizConditionResponseBody body;

    public static CreateCompositeBizConditionResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateCompositeBizConditionResponse self = new CreateCompositeBizConditionResponse();
        return TeaModel.build(map, self);
    }

    public CreateCompositeBizConditionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateCompositeBizConditionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateCompositeBizConditionResponse setBody(CreateCompositeBizConditionResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateCompositeBizConditionResponseBody getBody() {
        return this.body;
    }

}
