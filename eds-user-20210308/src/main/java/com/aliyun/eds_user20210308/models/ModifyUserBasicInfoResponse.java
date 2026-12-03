// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class ModifyUserBasicInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyUserBasicInfoResponseBody body;

    public static ModifyUserBasicInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyUserBasicInfoResponse self = new ModifyUserBasicInfoResponse();
        return TeaModel.build(map, self);
    }

    public ModifyUserBasicInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyUserBasicInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyUserBasicInfoResponse setBody(ModifyUserBasicInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyUserBasicInfoResponseBody getBody() {
        return this.body;
    }

}
