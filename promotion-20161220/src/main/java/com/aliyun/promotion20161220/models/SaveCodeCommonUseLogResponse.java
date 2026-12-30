// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class SaveCodeCommonUseLogResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SaveCodeCommonUseLogResponseBody body;

    public static SaveCodeCommonUseLogResponse build(java.util.Map<String, ?> map) throws Exception {
        SaveCodeCommonUseLogResponse self = new SaveCodeCommonUseLogResponse();
        return TeaModel.build(map, self);
    }

    public SaveCodeCommonUseLogResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SaveCodeCommonUseLogResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SaveCodeCommonUseLogResponse setBody(SaveCodeCommonUseLogResponseBody body) {
        this.body = body;
        return this;
    }
    public SaveCodeCommonUseLogResponseBody getBody() {
        return this.body;
    }

}
