// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class MigratePolicyGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public MigratePolicyGroupResponseBody body;

    public static MigratePolicyGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        MigratePolicyGroupResponse self = new MigratePolicyGroupResponse();
        return TeaModel.build(map, self);
    }

    public MigratePolicyGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public MigratePolicyGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public MigratePolicyGroupResponse setBody(MigratePolicyGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public MigratePolicyGroupResponseBody getBody() {
        return this.body;
    }

}
