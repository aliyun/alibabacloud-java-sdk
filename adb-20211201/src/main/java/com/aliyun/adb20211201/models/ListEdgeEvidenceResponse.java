// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class ListEdgeEvidenceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListEdgeEvidenceResponseBody body;

    public static ListEdgeEvidenceResponse build(java.util.Map<String, ?> map) throws Exception {
        ListEdgeEvidenceResponse self = new ListEdgeEvidenceResponse();
        return TeaModel.build(map, self);
    }

    public ListEdgeEvidenceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListEdgeEvidenceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListEdgeEvidenceResponse setBody(ListEdgeEvidenceResponseBody body) {
        this.body = body;
        return this;
    }
    public ListEdgeEvidenceResponseBody getBody() {
        return this.body;
    }

}
