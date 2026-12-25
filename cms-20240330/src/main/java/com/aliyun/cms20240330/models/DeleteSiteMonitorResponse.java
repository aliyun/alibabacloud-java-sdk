// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteSiteMonitorResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteSiteMonitorResponseBody body;

    public static DeleteSiteMonitorResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteSiteMonitorResponse self = new DeleteSiteMonitorResponse();
        return TeaModel.build(map, self);
    }

    public DeleteSiteMonitorResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteSiteMonitorResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteSiteMonitorResponse setBody(DeleteSiteMonitorResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteSiteMonitorResponseBody getBody() {
        return this.body;
    }

}
