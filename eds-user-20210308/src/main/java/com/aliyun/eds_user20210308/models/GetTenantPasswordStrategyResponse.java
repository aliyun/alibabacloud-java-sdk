// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class GetTenantPasswordStrategyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetTenantPasswordStrategyResponseBody body;

    public static GetTenantPasswordStrategyResponse build(java.util.Map<String, ?> map) throws Exception {
        GetTenantPasswordStrategyResponse self = new GetTenantPasswordStrategyResponse();
        return TeaModel.build(map, self);
    }

    public GetTenantPasswordStrategyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetTenantPasswordStrategyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetTenantPasswordStrategyResponse setBody(GetTenantPasswordStrategyResponseBody body) {
        this.body = body;
        return this;
    }
    public GetTenantPasswordStrategyResponseBody getBody() {
        return this.body;
    }

}
