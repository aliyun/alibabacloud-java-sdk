// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetDerivedIndexVersionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetDerivedIndexVersionResponseBody body;

    public static GetDerivedIndexVersionResponse build(java.util.Map<String, ?> map) throws Exception {
        GetDerivedIndexVersionResponse self = new GetDerivedIndexVersionResponse();
        return TeaModel.build(map, self);
    }

    public GetDerivedIndexVersionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetDerivedIndexVersionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetDerivedIndexVersionResponse setBody(GetDerivedIndexVersionResponseBody body) {
        this.body = body;
        return this;
    }
    public GetDerivedIndexVersionResponseBody getBody() {
        return this.body;
    }

}
