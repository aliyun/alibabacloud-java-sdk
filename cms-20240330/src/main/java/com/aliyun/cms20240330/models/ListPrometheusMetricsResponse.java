// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListPrometheusMetricsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListPrometheusMetricsResponseBody body;

    public static ListPrometheusMetricsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListPrometheusMetricsResponse self = new ListPrometheusMetricsResponse();
        return TeaModel.build(map, self);
    }

    public ListPrometheusMetricsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListPrometheusMetricsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListPrometheusMetricsResponse setBody(ListPrometheusMetricsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListPrometheusMetricsResponseBody getBody() {
        return this.body;
    }

}
