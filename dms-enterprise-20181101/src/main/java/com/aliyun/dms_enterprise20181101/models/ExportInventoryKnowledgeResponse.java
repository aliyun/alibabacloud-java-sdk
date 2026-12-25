// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ExportInventoryKnowledgeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ExportInventoryKnowledgeResponseBody body;

    public static ExportInventoryKnowledgeResponse build(java.util.Map<String, ?> map) throws Exception {
        ExportInventoryKnowledgeResponse self = new ExportInventoryKnowledgeResponse();
        return TeaModel.build(map, self);
    }

    public ExportInventoryKnowledgeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ExportInventoryKnowledgeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ExportInventoryKnowledgeResponse setBody(ExportInventoryKnowledgeResponseBody body) {
        this.body = body;
        return this;
    }
    public ExportInventoryKnowledgeResponseBody getBody() {
        return this.body;
    }

}
