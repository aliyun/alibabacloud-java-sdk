// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class AsyncExportInventoryKnowledgeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AsyncExportInventoryKnowledgeResponseBody body;

    public static AsyncExportInventoryKnowledgeResponse build(java.util.Map<String, ?> map) throws Exception {
        AsyncExportInventoryKnowledgeResponse self = new AsyncExportInventoryKnowledgeResponse();
        return TeaModel.build(map, self);
    }

    public AsyncExportInventoryKnowledgeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AsyncExportInventoryKnowledgeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AsyncExportInventoryKnowledgeResponse setBody(AsyncExportInventoryKnowledgeResponseBody body) {
        this.body = body;
        return this;
    }
    public AsyncExportInventoryKnowledgeResponseBody getBody() {
        return this.body;
    }

}
