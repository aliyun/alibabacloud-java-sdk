// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class LeadsDetailResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public LeadsDetailResponseBody body;

    public static LeadsDetailResponse build(java.util.Map<String, ?> map) throws Exception {
        LeadsDetailResponse self = new LeadsDetailResponse();
        return TeaModel.build(map, self);
    }

    public LeadsDetailResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public LeadsDetailResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public LeadsDetailResponse setBody(LeadsDetailResponseBody body) {
        this.body = body;
        return this;
    }
    public LeadsDetailResponseBody getBody() {
        return this.body;
    }

}
