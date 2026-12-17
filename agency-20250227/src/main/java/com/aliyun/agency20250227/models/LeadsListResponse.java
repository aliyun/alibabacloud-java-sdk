// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class LeadsListResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public LeadsListResponseBody body;

    public static LeadsListResponse build(java.util.Map<String, ?> map) throws Exception {
        LeadsListResponse self = new LeadsListResponse();
        return TeaModel.build(map, self);
    }

    public LeadsListResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public LeadsListResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public LeadsListResponse setBody(LeadsListResponseBody body) {
        this.body = body;
        return this;
    }
    public LeadsListResponseBody getBody() {
        return this.body;
    }

}
