// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMaterializedViewsUtilityResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetMaterializedViewsUtilityResponseBody body;

    public static GetMaterializedViewsUtilityResponse build(java.util.Map<String, ?> map) throws Exception {
        GetMaterializedViewsUtilityResponse self = new GetMaterializedViewsUtilityResponse();
        return TeaModel.build(map, self);
    }

    public GetMaterializedViewsUtilityResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetMaterializedViewsUtilityResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetMaterializedViewsUtilityResponse setBody(GetMaterializedViewsUtilityResponseBody body) {
        this.body = body;
        return this;
    }
    public GetMaterializedViewsUtilityResponseBody getBody() {
        return this.body;
    }

}
