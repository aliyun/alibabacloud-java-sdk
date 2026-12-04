// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterUtilityResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAutoClusterUtilityResponseBody body;

    public static GetAutoClusterUtilityResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAutoClusterUtilityResponse self = new GetAutoClusterUtilityResponse();
        return TeaModel.build(map, self);
    }

    public GetAutoClusterUtilityResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAutoClusterUtilityResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAutoClusterUtilityResponse setBody(GetAutoClusterUtilityResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAutoClusterUtilityResponseBody getBody() {
        return this.body;
    }

}
