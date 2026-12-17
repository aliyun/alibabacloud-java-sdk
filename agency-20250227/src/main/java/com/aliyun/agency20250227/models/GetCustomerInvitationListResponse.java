// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class GetCustomerInvitationListResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetCustomerInvitationListResponseBody body;

    public static GetCustomerInvitationListResponse build(java.util.Map<String, ?> map) throws Exception {
        GetCustomerInvitationListResponse self = new GetCustomerInvitationListResponse();
        return TeaModel.build(map, self);
    }

    public GetCustomerInvitationListResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetCustomerInvitationListResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetCustomerInvitationListResponse setBody(GetCustomerInvitationListResponseBody body) {
        this.body = body;
        return this;
    }
    public GetCustomerInvitationListResponseBody getBody() {
        return this.body;
    }

}
