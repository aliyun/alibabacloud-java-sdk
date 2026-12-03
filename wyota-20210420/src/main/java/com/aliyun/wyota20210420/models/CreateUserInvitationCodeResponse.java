// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class CreateUserInvitationCodeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateUserInvitationCodeResponseBody body;

    public static CreateUserInvitationCodeResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateUserInvitationCodeResponse self = new CreateUserInvitationCodeResponse();
        return TeaModel.build(map, self);
    }

    public CreateUserInvitationCodeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateUserInvitationCodeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateUserInvitationCodeResponse setBody(CreateUserInvitationCodeResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateUserInvitationCodeResponseBody getBody() {
        return this.body;
    }

}
