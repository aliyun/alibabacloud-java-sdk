// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class CreateProtectionGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateProtectionGroupResponseBody body;

    public static CreateProtectionGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateProtectionGroupResponse self = new CreateProtectionGroupResponse();
        return TeaModel.build(map, self);
    }

    public CreateProtectionGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateProtectionGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateProtectionGroupResponse setBody(CreateProtectionGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateProtectionGroupResponseBody getBody() {
        return this.body;
    }

}
