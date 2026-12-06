// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class VerifyAppInstanceLoginForPartnerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public VerifyAppInstanceLoginForPartnerResponseBody body;

    public static VerifyAppInstanceLoginForPartnerResponse build(java.util.Map<String, ?> map) throws Exception {
        VerifyAppInstanceLoginForPartnerResponse self = new VerifyAppInstanceLoginForPartnerResponse();
        return TeaModel.build(map, self);
    }

    public VerifyAppInstanceLoginForPartnerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public VerifyAppInstanceLoginForPartnerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public VerifyAppInstanceLoginForPartnerResponse setBody(VerifyAppInstanceLoginForPartnerResponseBody body) {
        this.body = body;
        return this;
    }
    public VerifyAppInstanceLoginForPartnerResponseBody getBody() {
        return this.body;
    }

}
