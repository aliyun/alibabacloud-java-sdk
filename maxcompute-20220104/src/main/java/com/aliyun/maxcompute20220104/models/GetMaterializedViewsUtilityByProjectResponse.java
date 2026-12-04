// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMaterializedViewsUtilityByProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetMaterializedViewsUtilityByProjectResponseBody body;

    public static GetMaterializedViewsUtilityByProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        GetMaterializedViewsUtilityByProjectResponse self = new GetMaterializedViewsUtilityByProjectResponse();
        return TeaModel.build(map, self);
    }

    public GetMaterializedViewsUtilityByProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetMaterializedViewsUtilityByProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetMaterializedViewsUtilityByProjectResponse setBody(GetMaterializedViewsUtilityByProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public GetMaterializedViewsUtilityByProjectResponseBody getBody() {
        return this.body;
    }

}
