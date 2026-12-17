// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListSubscriptionAndNotifyStrategiesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListSubscriptionAndNotifyStrategiesResponseBody body;

    public static ListSubscriptionAndNotifyStrategiesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListSubscriptionAndNotifyStrategiesResponse self = new ListSubscriptionAndNotifyStrategiesResponse();
        return TeaModel.build(map, self);
    }

    public ListSubscriptionAndNotifyStrategiesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListSubscriptionAndNotifyStrategiesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListSubscriptionAndNotifyStrategiesResponse setBody(ListSubscriptionAndNotifyStrategiesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListSubscriptionAndNotifyStrategiesResponseBody getBody() {
        return this.body;
    }

}
