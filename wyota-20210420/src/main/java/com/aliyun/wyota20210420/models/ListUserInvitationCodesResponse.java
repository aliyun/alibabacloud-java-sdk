// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ListUserInvitationCodesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListUserInvitationCodesResponseBody body;

    public static ListUserInvitationCodesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListUserInvitationCodesResponse self = new ListUserInvitationCodesResponse();
        return TeaModel.build(map, self);
    }

    public ListUserInvitationCodesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListUserInvitationCodesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListUserInvitationCodesResponse setBody(ListUserInvitationCodesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListUserInvitationCodesResponseBody getBody() {
        return this.body;
    }

}
