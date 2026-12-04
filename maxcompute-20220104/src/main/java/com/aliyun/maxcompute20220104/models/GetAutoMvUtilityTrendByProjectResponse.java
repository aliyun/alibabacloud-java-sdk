// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoMvUtilityTrendByProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAutoMvUtilityTrendByProjectResponseBody body;

    public static GetAutoMvUtilityTrendByProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAutoMvUtilityTrendByProjectResponse self = new GetAutoMvUtilityTrendByProjectResponse();
        return TeaModel.build(map, self);
    }

    public GetAutoMvUtilityTrendByProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAutoMvUtilityTrendByProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAutoMvUtilityTrendByProjectResponse setBody(GetAutoMvUtilityTrendByProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAutoMvUtilityTrendByProjectResponseBody getBody() {
        return this.body;
    }

}
