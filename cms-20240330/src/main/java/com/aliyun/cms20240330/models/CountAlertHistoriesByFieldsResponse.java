// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CountAlertHistoriesByFieldsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CountAlertHistoriesByFieldsResponseBody body;

    public static CountAlertHistoriesByFieldsResponse build(java.util.Map<String, ?> map) throws Exception {
        CountAlertHistoriesByFieldsResponse self = new CountAlertHistoriesByFieldsResponse();
        return TeaModel.build(map, self);
    }

    public CountAlertHistoriesByFieldsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CountAlertHistoriesByFieldsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CountAlertHistoriesByFieldsResponse setBody(CountAlertHistoriesByFieldsResponseBody body) {
        this.body = body;
        return this;
    }
    public CountAlertHistoriesByFieldsResponseBody getBody() {
        return this.body;
    }

}
