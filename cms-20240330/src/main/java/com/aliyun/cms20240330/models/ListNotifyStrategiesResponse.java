// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListNotifyStrategiesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListNotifyStrategiesResponseBody body;

    public static ListNotifyStrategiesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListNotifyStrategiesResponse self = new ListNotifyStrategiesResponse();
        return TeaModel.build(map, self);
    }

    public ListNotifyStrategiesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListNotifyStrategiesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListNotifyStrategiesResponse setBody(ListNotifyStrategiesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListNotifyStrategiesResponseBody getBody() {
        return this.body;
    }

}
