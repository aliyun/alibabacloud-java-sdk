// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoMvUtilityByProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAutoMvUtilityByProjectResponseBody body;

    public static GetAutoMvUtilityByProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAutoMvUtilityByProjectResponse self = new GetAutoMvUtilityByProjectResponse();
        return TeaModel.build(map, self);
    }

    public GetAutoMvUtilityByProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAutoMvUtilityByProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAutoMvUtilityByProjectResponse setBody(GetAutoMvUtilityByProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAutoMvUtilityByProjectResponseBody getBody() {
        return this.body;
    }

}
