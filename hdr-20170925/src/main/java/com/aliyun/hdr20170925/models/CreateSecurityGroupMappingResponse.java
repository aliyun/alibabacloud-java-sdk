// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class CreateSecurityGroupMappingResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateSecurityGroupMappingResponseBody body;

    public static CreateSecurityGroupMappingResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateSecurityGroupMappingResponse self = new CreateSecurityGroupMappingResponse();
        return TeaModel.build(map, self);
    }

    public CreateSecurityGroupMappingResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateSecurityGroupMappingResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateSecurityGroupMappingResponse setBody(CreateSecurityGroupMappingResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateSecurityGroupMappingResponseBody getBody() {
        return this.body;
    }

}
