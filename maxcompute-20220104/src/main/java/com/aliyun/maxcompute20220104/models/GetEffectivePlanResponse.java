// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetEffectivePlanResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetEffectivePlanResponseBody body;

    public static GetEffectivePlanResponse build(java.util.Map<String, ?> map) throws Exception {
        GetEffectivePlanResponse self = new GetEffectivePlanResponse();
        return TeaModel.build(map, self);
    }

    public GetEffectivePlanResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetEffectivePlanResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetEffectivePlanResponse setBody(GetEffectivePlanResponseBody body) {
        this.body = body;
        return this;
    }
    public GetEffectivePlanResponseBody getBody() {
        return this.body;
    }

}
