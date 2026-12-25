// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateSubscriptionAndNotifyStrategyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateSubscriptionAndNotifyStrategyResponseBody body;

    public static UpdateSubscriptionAndNotifyStrategyResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateSubscriptionAndNotifyStrategyResponse self = new UpdateSubscriptionAndNotifyStrategyResponse();
        return TeaModel.build(map, self);
    }

    public UpdateSubscriptionAndNotifyStrategyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateSubscriptionAndNotifyStrategyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateSubscriptionAndNotifyStrategyResponse setBody(UpdateSubscriptionAndNotifyStrategyResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateSubscriptionAndNotifyStrategyResponseBody getBody() {
        return this.body;
    }

}
