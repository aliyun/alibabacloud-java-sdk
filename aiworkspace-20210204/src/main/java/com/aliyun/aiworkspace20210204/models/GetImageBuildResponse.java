// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiworkspace20210204.models;

import com.aliyun.tea.*;

public class GetImageBuildResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetImageBuildResponseBody body;

    public static GetImageBuildResponse build(java.util.Map<String, ?> map) throws Exception {
        GetImageBuildResponse self = new GetImageBuildResponse();
        return TeaModel.build(map, self);
    }

    public GetImageBuildResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetImageBuildResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetImageBuildResponse setBody(GetImageBuildResponseBody body) {
        this.body = body;
        return this;
    }
    public GetImageBuildResponseBody getBody() {
        return this.body;
    }

}
