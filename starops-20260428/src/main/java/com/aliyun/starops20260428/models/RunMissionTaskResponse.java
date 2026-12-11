// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class RunMissionTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RunMissionTaskResponseBody body;

    public static RunMissionTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        RunMissionTaskResponse self = new RunMissionTaskResponse();
        return TeaModel.build(map, self);
    }

    public RunMissionTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RunMissionTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RunMissionTaskResponse setBody(RunMissionTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public RunMissionTaskResponseBody getBody() {
        return this.body;
    }

}
