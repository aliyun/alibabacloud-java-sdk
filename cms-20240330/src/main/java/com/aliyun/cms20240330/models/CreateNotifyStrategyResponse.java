// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateNotifyStrategyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateNotifyStrategyResponseBody body;

    public static CreateNotifyStrategyResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateNotifyStrategyResponse self = new CreateNotifyStrategyResponse();
        return TeaModel.build(map, self);
    }

    public CreateNotifyStrategyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateNotifyStrategyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateNotifyStrategyResponse setBody(CreateNotifyStrategyResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateNotifyStrategyResponseBody getBody() {
        return this.body;
    }

}
