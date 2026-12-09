// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class ModifyInstanceMetadataResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyInstanceMetadataResponseBody body;

    public static ModifyInstanceMetadataResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyInstanceMetadataResponse self = new ModifyInstanceMetadataResponse();
        return TeaModel.build(map, self);
    }

    public ModifyInstanceMetadataResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyInstanceMetadataResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyInstanceMetadataResponse setBody(ModifyInstanceMetadataResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyInstanceMetadataResponseBody getBody() {
        return this.body;
    }

}
