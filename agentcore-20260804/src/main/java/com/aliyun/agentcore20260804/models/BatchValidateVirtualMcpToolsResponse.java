// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class BatchValidateVirtualMcpToolsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public BatchValidateVirtualMcpToolsResponseBody body;

    public static BatchValidateVirtualMcpToolsResponse build(java.util.Map<String, ?> map) throws Exception {
        BatchValidateVirtualMcpToolsResponse self = new BatchValidateVirtualMcpToolsResponse();
        return TeaModel.build(map, self);
    }

    public BatchValidateVirtualMcpToolsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public BatchValidateVirtualMcpToolsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public BatchValidateVirtualMcpToolsResponse setBody(BatchValidateVirtualMcpToolsResponseBody body) {
        this.body = body;
        return this;
    }
    public BatchValidateVirtualMcpToolsResponseBody getBody() {
        return this.body;
    }

}
