// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DeleteProtectionGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteProtectionGroupResponseBody body;

    public static DeleteProtectionGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteProtectionGroupResponse self = new DeleteProtectionGroupResponse();
        return TeaModel.build(map, self);
    }

    public DeleteProtectionGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteProtectionGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteProtectionGroupResponse setBody(DeleteProtectionGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteProtectionGroupResponseBody getBody() {
        return this.body;
    }

}
