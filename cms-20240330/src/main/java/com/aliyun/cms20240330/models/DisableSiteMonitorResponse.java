// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DisableSiteMonitorResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DisableSiteMonitorResponseBody body;

    public static DisableSiteMonitorResponse build(java.util.Map<String, ?> map) throws Exception {
        DisableSiteMonitorResponse self = new DisableSiteMonitorResponse();
        return TeaModel.build(map, self);
    }

    public DisableSiteMonitorResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DisableSiteMonitorResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DisableSiteMonitorResponse setBody(DisableSiteMonitorResponseBody body) {
        this.body = body;
        return this;
    }
    public DisableSiteMonitorResponseBody getBody() {
        return this.body;
    }

}
