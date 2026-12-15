// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class DownloadProtectedOriginalResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DownloadProtectedOriginalResponseBody body;

    public static DownloadProtectedOriginalResponse build(java.util.Map<String, ?> map) throws Exception {
        DownloadProtectedOriginalResponse self = new DownloadProtectedOriginalResponse();
        return TeaModel.build(map, self);
    }

    public DownloadProtectedOriginalResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DownloadProtectedOriginalResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DownloadProtectedOriginalResponse setBody(DownloadProtectedOriginalResponseBody body) {
        this.body = body;
        return this;
    }
    public DownloadProtectedOriginalResponseBody getBody() {
        return this.body;
    }

}
