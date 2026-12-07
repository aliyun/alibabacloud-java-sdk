// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class GetRightsDashboardResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetRightsDashboardResponseBody body;

    public static GetRightsDashboardResponse build(java.util.Map<String, ?> map) throws Exception {
        GetRightsDashboardResponse self = new GetRightsDashboardResponse();
        return TeaModel.build(map, self);
    }

    public GetRightsDashboardResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetRightsDashboardResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetRightsDashboardResponse setBody(GetRightsDashboardResponseBody body) {
        this.body = body;
        return this;
    }
    public GetRightsDashboardResponseBody getBody() {
        return this.body;
    }

}
