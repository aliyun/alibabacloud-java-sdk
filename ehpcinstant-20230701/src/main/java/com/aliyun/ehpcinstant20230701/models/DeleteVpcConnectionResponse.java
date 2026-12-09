// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class DeleteVpcConnectionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteVpcConnectionResponseBody body;

    public static DeleteVpcConnectionResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteVpcConnectionResponse self = new DeleteVpcConnectionResponse();
        return TeaModel.build(map, self);
    }

    public DeleteVpcConnectionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteVpcConnectionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteVpcConnectionResponse setBody(DeleteVpcConnectionResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteVpcConnectionResponseBody getBody() {
        return this.body;
    }

}
