// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetSiteMonitorResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSiteMonitorResponseBody body;

    public static GetSiteMonitorResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSiteMonitorResponse self = new GetSiteMonitorResponse();
        return TeaModel.build(map, self);
    }

    public GetSiteMonitorResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSiteMonitorResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSiteMonitorResponse setBody(GetSiteMonitorResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSiteMonitorResponseBody getBody() {
        return this.body;
    }

}
