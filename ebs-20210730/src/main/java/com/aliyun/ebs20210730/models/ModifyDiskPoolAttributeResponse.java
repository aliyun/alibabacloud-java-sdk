// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class ModifyDiskPoolAttributeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyDiskPoolAttributeResponseBody body;

    public static ModifyDiskPoolAttributeResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyDiskPoolAttributeResponse self = new ModifyDiskPoolAttributeResponse();
        return TeaModel.build(map, self);
    }

    public ModifyDiskPoolAttributeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyDiskPoolAttributeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyDiskPoolAttributeResponse setBody(ModifyDiskPoolAttributeResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyDiskPoolAttributeResponseBody getBody() {
        return this.body;
    }

}
