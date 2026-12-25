// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class GetMetaAgentTrialPurchaseStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetMetaAgentTrialPurchaseStatusResponseBody body;

    public static GetMetaAgentTrialPurchaseStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        GetMetaAgentTrialPurchaseStatusResponse self = new GetMetaAgentTrialPurchaseStatusResponse();
        return TeaModel.build(map, self);
    }

    public GetMetaAgentTrialPurchaseStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetMetaAgentTrialPurchaseStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetMetaAgentTrialPurchaseStatusResponse setBody(GetMetaAgentTrialPurchaseStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public GetMetaAgentTrialPurchaseStatusResponseBody getBody() {
        return this.body;
    }

}
