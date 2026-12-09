// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class UpdateSchedulingPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateSchedulingPolicyResponseBody body;

    public static UpdateSchedulingPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateSchedulingPolicyResponse self = new UpdateSchedulingPolicyResponse();
        return TeaModel.build(map, self);
    }

    public UpdateSchedulingPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateSchedulingPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateSchedulingPolicyResponse setBody(UpdateSchedulingPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateSchedulingPolicyResponseBody getBody() {
        return this.body;
    }

}
