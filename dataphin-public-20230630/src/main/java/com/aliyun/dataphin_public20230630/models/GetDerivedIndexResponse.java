// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetDerivedIndexResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetDerivedIndexResponseBody body;

    public static GetDerivedIndexResponse build(java.util.Map<String, ?> map) throws Exception {
        GetDerivedIndexResponse self = new GetDerivedIndexResponse();
        return TeaModel.build(map, self);
    }

    public GetDerivedIndexResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetDerivedIndexResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetDerivedIndexResponse setBody(GetDerivedIndexResponseBody body) {
        this.body = body;
        return this;
    }
    public GetDerivedIndexResponseBody getBody() {
        return this.body;
    }

}
