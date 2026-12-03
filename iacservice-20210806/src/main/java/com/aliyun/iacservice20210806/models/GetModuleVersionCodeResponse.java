// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.iacservice20210806.models;

import com.aliyun.tea.*;

public class GetModuleVersionCodeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetModuleVersionCodeResponseBody body;

    public static GetModuleVersionCodeResponse build(java.util.Map<String, ?> map) throws Exception {
        GetModuleVersionCodeResponse self = new GetModuleVersionCodeResponse();
        return TeaModel.build(map, self);
    }

    public GetModuleVersionCodeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetModuleVersionCodeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetModuleVersionCodeResponse setBody(GetModuleVersionCodeResponseBody body) {
        this.body = body;
        return this;
    }
    public GetModuleVersionCodeResponseBody getBody() {
        return this.body;
    }

}
