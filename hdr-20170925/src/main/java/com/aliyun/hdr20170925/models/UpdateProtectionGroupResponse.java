// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class UpdateProtectionGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateProtectionGroupResponseBody body;

    public static UpdateProtectionGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateProtectionGroupResponse self = new UpdateProtectionGroupResponse();
        return TeaModel.build(map, self);
    }

    public UpdateProtectionGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateProtectionGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateProtectionGroupResponse setBody(UpdateProtectionGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateProtectionGroupResponseBody getBody() {
        return this.body;
    }

}
