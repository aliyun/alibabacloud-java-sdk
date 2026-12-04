// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class GetAgentUsageEntitlementResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAgentUsageEntitlementResponseBody body;

    public static GetAgentUsageEntitlementResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAgentUsageEntitlementResponse self = new GetAgentUsageEntitlementResponse();
        return TeaModel.build(map, self);
    }

    public GetAgentUsageEntitlementResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAgentUsageEntitlementResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAgentUsageEntitlementResponse setBody(GetAgentUsageEntitlementResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAgentUsageEntitlementResponseBody getBody() {
        return this.body;
    }

}
