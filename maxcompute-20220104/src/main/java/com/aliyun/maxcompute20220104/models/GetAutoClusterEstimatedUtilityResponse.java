// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterEstimatedUtilityResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAutoClusterEstimatedUtilityResponseBody body;

    public static GetAutoClusterEstimatedUtilityResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAutoClusterEstimatedUtilityResponse self = new GetAutoClusterEstimatedUtilityResponse();
        return TeaModel.build(map, self);
    }

    public GetAutoClusterEstimatedUtilityResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAutoClusterEstimatedUtilityResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAutoClusterEstimatedUtilityResponse setBody(GetAutoClusterEstimatedUtilityResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAutoClusterEstimatedUtilityResponseBody getBody() {
        return this.body;
    }

}
