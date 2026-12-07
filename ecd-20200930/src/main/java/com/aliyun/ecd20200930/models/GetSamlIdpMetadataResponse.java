// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class GetSamlIdpMetadataResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSamlIdpMetadataResponseBody body;

    public static GetSamlIdpMetadataResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSamlIdpMetadataResponse self = new GetSamlIdpMetadataResponse();
        return TeaModel.build(map, self);
    }

    public GetSamlIdpMetadataResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSamlIdpMetadataResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSamlIdpMetadataResponse setBody(GetSamlIdpMetadataResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSamlIdpMetadataResponseBody getBody() {
        return this.body;
    }

}
