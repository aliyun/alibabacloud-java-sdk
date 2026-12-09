// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.selectdb20230522.models;

import com.aliyun.tea.*;

public class CreateAIResourceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateAIResourceResponseBody body;

    public static CreateAIResourceResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateAIResourceResponse self = new CreateAIResourceResponse();
        return TeaModel.build(map, self);
    }

    public CreateAIResourceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateAIResourceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateAIResourceResponse setBody(CreateAIResourceResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateAIResourceResponseBody getBody() {
        return this.body;
    }

}
