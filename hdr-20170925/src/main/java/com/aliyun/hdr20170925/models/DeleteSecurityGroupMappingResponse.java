// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DeleteSecurityGroupMappingResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteSecurityGroupMappingResponseBody body;

    public static DeleteSecurityGroupMappingResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteSecurityGroupMappingResponse self = new DeleteSecurityGroupMappingResponse();
        return TeaModel.build(map, self);
    }

    public DeleteSecurityGroupMappingResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteSecurityGroupMappingResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteSecurityGroupMappingResponse setBody(DeleteSecurityGroupMappingResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteSecurityGroupMappingResponseBody getBody() {
        return this.body;
    }

}
