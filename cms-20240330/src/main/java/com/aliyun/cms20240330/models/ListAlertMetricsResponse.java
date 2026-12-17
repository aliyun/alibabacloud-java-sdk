// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertMetricsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAlertMetricsResponseBody body;

    public static ListAlertMetricsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAlertMetricsResponse self = new ListAlertMetricsResponse();
        return TeaModel.build(map, self);
    }

    public ListAlertMetricsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAlertMetricsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAlertMetricsResponse setBody(ListAlertMetricsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAlertMetricsResponseBody getBody() {
        return this.body;
    }

}
