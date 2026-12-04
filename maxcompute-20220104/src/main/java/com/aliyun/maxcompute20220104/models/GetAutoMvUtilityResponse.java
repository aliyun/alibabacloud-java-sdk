// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoMvUtilityResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAutoMvUtilityResponseBody body;

    public static GetAutoMvUtilityResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAutoMvUtilityResponse self = new GetAutoMvUtilityResponse();
        return TeaModel.build(map, self);
    }

    public GetAutoMvUtilityResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAutoMvUtilityResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAutoMvUtilityResponse setBody(GetAutoMvUtilityResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAutoMvUtilityResponseBody getBody() {
        return this.body;
    }

}
