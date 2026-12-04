// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class GetAgentUsageOverviewResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAgentUsageOverviewResponseBody body;

    public static GetAgentUsageOverviewResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAgentUsageOverviewResponse self = new GetAgentUsageOverviewResponse();
        return TeaModel.build(map, self);
    }

    public GetAgentUsageOverviewResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAgentUsageOverviewResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAgentUsageOverviewResponse setBody(GetAgentUsageOverviewResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAgentUsageOverviewResponseBody getBody() {
        return this.body;
    }

}
