// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CountAlertHistoriesByTimeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CountAlertHistoriesByTimeResponseBody body;

    public static CountAlertHistoriesByTimeResponse build(java.util.Map<String, ?> map) throws Exception {
        CountAlertHistoriesByTimeResponse self = new CountAlertHistoriesByTimeResponse();
        return TeaModel.build(map, self);
    }

    public CountAlertHistoriesByTimeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CountAlertHistoriesByTimeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CountAlertHistoriesByTimeResponse setBody(CountAlertHistoriesByTimeResponseBody body) {
        this.body = body;
        return this;
    }
    public CountAlertHistoriesByTimeResponseBody getBody() {
        return this.body;
    }

}
