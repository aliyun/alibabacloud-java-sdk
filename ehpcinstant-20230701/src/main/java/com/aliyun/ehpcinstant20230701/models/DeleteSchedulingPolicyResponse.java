// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class DeleteSchedulingPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteSchedulingPolicyResponseBody body;

    public static DeleteSchedulingPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteSchedulingPolicyResponse self = new DeleteSchedulingPolicyResponse();
        return TeaModel.build(map, self);
    }

    public DeleteSchedulingPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteSchedulingPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteSchedulingPolicyResponse setBody(DeleteSchedulingPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteSchedulingPolicyResponseBody getBody() {
        return this.body;
    }

}
