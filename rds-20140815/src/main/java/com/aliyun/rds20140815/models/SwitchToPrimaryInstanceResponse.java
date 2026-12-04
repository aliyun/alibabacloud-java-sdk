// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class SwitchToPrimaryInstanceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SwitchToPrimaryInstanceResponseBody body;

    public static SwitchToPrimaryInstanceResponse build(java.util.Map<String, ?> map) throws Exception {
        SwitchToPrimaryInstanceResponse self = new SwitchToPrimaryInstanceResponse();
        return TeaModel.build(map, self);
    }

    public SwitchToPrimaryInstanceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SwitchToPrimaryInstanceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SwitchToPrimaryInstanceResponse setBody(SwitchToPrimaryInstanceResponseBody body) {
        this.body = body;
        return this;
    }
    public SwitchToPrimaryInstanceResponseBody getBody() {
        return this.body;
    }

}
