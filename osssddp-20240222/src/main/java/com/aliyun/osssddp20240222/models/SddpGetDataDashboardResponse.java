// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpGetDataDashboardResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpGetDataDashboardResponseBody body;

    public static SddpGetDataDashboardResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpGetDataDashboardResponse self = new SddpGetDataDashboardResponse();
        return TeaModel.build(map, self);
    }

    public SddpGetDataDashboardResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpGetDataDashboardResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpGetDataDashboardResponse setBody(SddpGetDataDashboardResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpGetDataDashboardResponseBody getBody() {
        return this.body;
    }

}
