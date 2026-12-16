// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GenerateAppInstanceShareUrlForPartnerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GenerateAppInstanceShareUrlForPartnerResponseBody body;

    public static GenerateAppInstanceShareUrlForPartnerResponse build(java.util.Map<String, ?> map) throws Exception {
        GenerateAppInstanceShareUrlForPartnerResponse self = new GenerateAppInstanceShareUrlForPartnerResponse();
        return TeaModel.build(map, self);
    }

    public GenerateAppInstanceShareUrlForPartnerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GenerateAppInstanceShareUrlForPartnerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GenerateAppInstanceShareUrlForPartnerResponse setBody(GenerateAppInstanceShareUrlForPartnerResponseBody body) {
        this.body = body;
        return this;
    }
    public GenerateAppInstanceShareUrlForPartnerResponseBody getBody() {
        return this.body;
    }

}
