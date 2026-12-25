// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateSubscriptionAndNotifyStrategyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateSubscriptionAndNotifyStrategyResponseBody body;

    public static CreateSubscriptionAndNotifyStrategyResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateSubscriptionAndNotifyStrategyResponse self = new CreateSubscriptionAndNotifyStrategyResponse();
        return TeaModel.build(map, self);
    }

    public CreateSubscriptionAndNotifyStrategyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateSubscriptionAndNotifyStrategyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateSubscriptionAndNotifyStrategyResponse setBody(CreateSubscriptionAndNotifyStrategyResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateSubscriptionAndNotifyStrategyResponseBody getBody() {
        return this.body;
    }

}
