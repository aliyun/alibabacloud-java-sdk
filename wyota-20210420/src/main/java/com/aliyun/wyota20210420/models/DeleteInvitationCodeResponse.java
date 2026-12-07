// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class DeleteInvitationCodeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteInvitationCodeResponseBody body;

    public static DeleteInvitationCodeResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteInvitationCodeResponse self = new DeleteInvitationCodeResponse();
        return TeaModel.build(map, self);
    }

    public DeleteInvitationCodeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteInvitationCodeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteInvitationCodeResponse setBody(DeleteInvitationCodeResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteInvitationCodeResponseBody getBody() {
        return this.body;
    }

}
