// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableSiteMonitorResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EnableSiteMonitorResponseBody body;

    public static EnableSiteMonitorResponse build(java.util.Map<String, ?> map) throws Exception {
        EnableSiteMonitorResponse self = new EnableSiteMonitorResponse();
        return TeaModel.build(map, self);
    }

    public EnableSiteMonitorResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EnableSiteMonitorResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EnableSiteMonitorResponse setBody(EnableSiteMonitorResponseBody body) {
        this.body = body;
        return this;
    }
    public EnableSiteMonitorResponseBody getBody() {
        return this.body;
    }

}
