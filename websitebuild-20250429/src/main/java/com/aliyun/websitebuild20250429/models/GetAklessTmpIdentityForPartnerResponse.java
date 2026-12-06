// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetAklessTmpIdentityForPartnerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAklessTmpIdentityForPartnerResponseBody body;

    public static GetAklessTmpIdentityForPartnerResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAklessTmpIdentityForPartnerResponse self = new GetAklessTmpIdentityForPartnerResponse();
        return TeaModel.build(map, self);
    }

    public GetAklessTmpIdentityForPartnerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAklessTmpIdentityForPartnerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAklessTmpIdentityForPartnerResponse setBody(GetAklessTmpIdentityForPartnerResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAklessTmpIdentityForPartnerResponseBody getBody() {
        return this.body;
    }

}
