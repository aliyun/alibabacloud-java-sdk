// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterUtilityByProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAutoClusterUtilityByProjectResponseBody body;

    public static GetAutoClusterUtilityByProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAutoClusterUtilityByProjectResponse self = new GetAutoClusterUtilityByProjectResponse();
        return TeaModel.build(map, self);
    }

    public GetAutoClusterUtilityByProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAutoClusterUtilityByProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAutoClusterUtilityByProjectResponse setBody(GetAutoClusterUtilityByProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAutoClusterUtilityByProjectResponseBody getBody() {
        return this.body;
    }

}
