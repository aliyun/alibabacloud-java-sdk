// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateUserTicketResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateUserTicketResponseBody body;

    public static CreateUserTicketResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateUserTicketResponse self = new CreateUserTicketResponse();
        return TeaModel.build(map, self);
    }

    public CreateUserTicketResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateUserTicketResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateUserTicketResponse setBody(CreateUserTicketResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateUserTicketResponseBody getBody() {
        return this.body;
    }

}
