// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class AddProtectionEntitiesIntoGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AddProtectionEntitiesIntoGroupResponseBody body;

    public static AddProtectionEntitiesIntoGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        AddProtectionEntitiesIntoGroupResponse self = new AddProtectionEntitiesIntoGroupResponse();
        return TeaModel.build(map, self);
    }

    public AddProtectionEntitiesIntoGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AddProtectionEntitiesIntoGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AddProtectionEntitiesIntoGroupResponse setBody(AddProtectionEntitiesIntoGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public AddProtectionEntitiesIntoGroupResponseBody getBody() {
        return this.body;
    }

}
