// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class RemoveProtectionEntitiesFromGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RemoveProtectionEntitiesFromGroupResponseBody body;

    public static RemoveProtectionEntitiesFromGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        RemoveProtectionEntitiesFromGroupResponse self = new RemoveProtectionEntitiesFromGroupResponse();
        return TeaModel.build(map, self);
    }

    public RemoveProtectionEntitiesFromGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RemoveProtectionEntitiesFromGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RemoveProtectionEntitiesFromGroupResponse setBody(RemoveProtectionEntitiesFromGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public RemoveProtectionEntitiesFromGroupResponseBody getBody() {
        return this.body;
    }

}
