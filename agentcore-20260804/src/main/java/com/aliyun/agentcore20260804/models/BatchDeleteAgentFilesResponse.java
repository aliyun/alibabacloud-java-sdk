// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class BatchDeleteAgentFilesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public BatchDeleteAgentFilesResponseBody body;

    public static BatchDeleteAgentFilesResponse build(java.util.Map<String, ?> map) throws Exception {
        BatchDeleteAgentFilesResponse self = new BatchDeleteAgentFilesResponse();
        return TeaModel.build(map, self);
    }

    public BatchDeleteAgentFilesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public BatchDeleteAgentFilesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public BatchDeleteAgentFilesResponse setBody(BatchDeleteAgentFilesResponseBody body) {
        this.body = body;
        return this;
    }
    public BatchDeleteAgentFilesResponseBody getBody() {
        return this.body;
    }

}
