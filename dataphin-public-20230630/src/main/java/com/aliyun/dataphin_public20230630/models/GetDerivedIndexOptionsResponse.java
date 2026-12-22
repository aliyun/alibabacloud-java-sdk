// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetDerivedIndexOptionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetDerivedIndexOptionsResponseBody body;

    public static GetDerivedIndexOptionsResponse build(java.util.Map<String, ?> map) throws Exception {
        GetDerivedIndexOptionsResponse self = new GetDerivedIndexOptionsResponse();
        return TeaModel.build(map, self);
    }

    public GetDerivedIndexOptionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetDerivedIndexOptionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetDerivedIndexOptionsResponse setBody(GetDerivedIndexOptionsResponseBody body) {
        this.body = body;
        return this;
    }
    public GetDerivedIndexOptionsResponseBody getBody() {
        return this.body;
    }

}
