// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoMvUtilityTrendResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAutoMvUtilityTrendResponseBody body;

    public static GetAutoMvUtilityTrendResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAutoMvUtilityTrendResponse self = new GetAutoMvUtilityTrendResponse();
        return TeaModel.build(map, self);
    }

    public GetAutoMvUtilityTrendResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAutoMvUtilityTrendResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAutoMvUtilityTrendResponse setBody(GetAutoMvUtilityTrendResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAutoMvUtilityTrendResponseBody getBody() {
        return this.body;
    }

}
