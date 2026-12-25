// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateSiteMonitorResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateSiteMonitorResponseBody body;

    public static UpdateSiteMonitorResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateSiteMonitorResponse self = new UpdateSiteMonitorResponse();
        return TeaModel.build(map, self);
    }

    public UpdateSiteMonitorResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateSiteMonitorResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateSiteMonitorResponse setBody(UpdateSiteMonitorResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateSiteMonitorResponseBody getBody() {
        return this.body;
    }

}
