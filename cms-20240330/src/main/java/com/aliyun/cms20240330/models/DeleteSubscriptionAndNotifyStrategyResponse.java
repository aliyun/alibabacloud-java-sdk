// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteSubscriptionAndNotifyStrategyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteSubscriptionAndNotifyStrategyResponseBody body;

    public static DeleteSubscriptionAndNotifyStrategyResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteSubscriptionAndNotifyStrategyResponse self = new DeleteSubscriptionAndNotifyStrategyResponse();
        return TeaModel.build(map, self);
    }

    public DeleteSubscriptionAndNotifyStrategyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteSubscriptionAndNotifyStrategyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteSubscriptionAndNotifyStrategyResponse setBody(DeleteSubscriptionAndNotifyStrategyResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteSubscriptionAndNotifyStrategyResponseBody getBody() {
        return this.body;
    }

}
