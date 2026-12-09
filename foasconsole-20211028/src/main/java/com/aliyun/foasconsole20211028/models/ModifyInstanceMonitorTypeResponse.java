// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class ModifyInstanceMonitorTypeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyInstanceMonitorTypeResponseBody body;

    public static ModifyInstanceMonitorTypeResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyInstanceMonitorTypeResponse self = new ModifyInstanceMonitorTypeResponse();
        return TeaModel.build(map, self);
    }

    public ModifyInstanceMonitorTypeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyInstanceMonitorTypeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyInstanceMonitorTypeResponse setBody(ModifyInstanceMonitorTypeResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyInstanceMonitorTypeResponseBody getBody() {
        return this.body;
    }

}
