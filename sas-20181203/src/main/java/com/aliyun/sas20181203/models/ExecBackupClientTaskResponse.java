// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ExecBackupClientTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ExecBackupClientTaskResponseBody body;

    public static ExecBackupClientTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        ExecBackupClientTaskResponse self = new ExecBackupClientTaskResponse();
        return TeaModel.build(map, self);
    }

    public ExecBackupClientTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ExecBackupClientTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ExecBackupClientTaskResponse setBody(ExecBackupClientTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public ExecBackupClientTaskResponseBody getBody() {
        return this.body;
    }

}
