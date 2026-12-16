// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ModifyP2pDesktopEgressModeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyP2pDesktopEgressModeResponseBody body;

    public static ModifyP2pDesktopEgressModeResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyP2pDesktopEgressModeResponse self = new ModifyP2pDesktopEgressModeResponse();
        return TeaModel.build(map, self);
    }

    public ModifyP2pDesktopEgressModeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyP2pDesktopEgressModeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyP2pDesktopEgressModeResponse setBody(ModifyP2pDesktopEgressModeResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyP2pDesktopEgressModeResponseBody getBody() {
        return this.body;
    }

}
