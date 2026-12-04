// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterEstimatedUtilityByProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAutoClusterEstimatedUtilityByProjectResponseBody body;

    public static GetAutoClusterEstimatedUtilityByProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAutoClusterEstimatedUtilityByProjectResponse self = new GetAutoClusterEstimatedUtilityByProjectResponse();
        return TeaModel.build(map, self);
    }

    public GetAutoClusterEstimatedUtilityByProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAutoClusterEstimatedUtilityByProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAutoClusterEstimatedUtilityByProjectResponse setBody(GetAutoClusterEstimatedUtilityByProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAutoClusterEstimatedUtilityByProjectResponseBody getBody() {
        return this.body;
    }

}
