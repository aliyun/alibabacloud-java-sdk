// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetServiceDictionaryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetServiceDictionaryResponseBody body;

    public static GetServiceDictionaryResponse build(java.util.Map<String, ?> map) throws Exception {
        GetServiceDictionaryResponse self = new GetServiceDictionaryResponse();
        return TeaModel.build(map, self);
    }

    public GetServiceDictionaryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetServiceDictionaryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetServiceDictionaryResponse setBody(GetServiceDictionaryResponseBody body) {
        this.body = body;
        return this;
    }
    public GetServiceDictionaryResponseBody getBody() {
        return this.body;
    }

}
