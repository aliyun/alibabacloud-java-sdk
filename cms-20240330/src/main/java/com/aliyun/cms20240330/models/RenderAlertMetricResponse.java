// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class RenderAlertMetricResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RenderAlertMetricResponseBody body;

    public static RenderAlertMetricResponse build(java.util.Map<String, ?> map) throws Exception {
        RenderAlertMetricResponse self = new RenderAlertMetricResponse();
        return TeaModel.build(map, self);
    }

    public RenderAlertMetricResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RenderAlertMetricResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RenderAlertMetricResponse setBody(RenderAlertMetricResponseBody body) {
        this.body = body;
        return this;
    }
    public RenderAlertMetricResponseBody getBody() {
        return this.body;
    }

}
