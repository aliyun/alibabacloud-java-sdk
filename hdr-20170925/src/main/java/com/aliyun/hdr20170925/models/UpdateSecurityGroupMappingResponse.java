// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class UpdateSecurityGroupMappingResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateSecurityGroupMappingResponseBody body;

    public static UpdateSecurityGroupMappingResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateSecurityGroupMappingResponse self = new UpdateSecurityGroupMappingResponse();
        return TeaModel.build(map, self);
    }

    public UpdateSecurityGroupMappingResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateSecurityGroupMappingResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateSecurityGroupMappingResponse setBody(UpdateSecurityGroupMappingResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateSecurityGroupMappingResponseBody getBody() {
        return this.body;
    }

}
