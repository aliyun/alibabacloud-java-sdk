// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyMonitorAccountsModeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyMonitorAccountsModeResponseBody body;

    public static ModifyMonitorAccountsModeResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyMonitorAccountsModeResponse self = new ModifyMonitorAccountsModeResponse();
        return TeaModel.build(map, self);
    }

    public ModifyMonitorAccountsModeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyMonitorAccountsModeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyMonitorAccountsModeResponse setBody(ModifyMonitorAccountsModeResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyMonitorAccountsModeResponseBody getBody() {
        return this.body;
    }

}
