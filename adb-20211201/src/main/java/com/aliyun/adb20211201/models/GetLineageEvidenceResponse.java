// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class GetLineageEvidenceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetLineageEvidenceResponseBody body;

    public static GetLineageEvidenceResponse build(java.util.Map<String, ?> map) throws Exception {
        GetLineageEvidenceResponse self = new GetLineageEvidenceResponse();
        return TeaModel.build(map, self);
    }

    public GetLineageEvidenceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetLineageEvidenceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetLineageEvidenceResponse setBody(GetLineageEvidenceResponseBody body) {
        this.body = body;
        return this;
    }
    public GetLineageEvidenceResponseBody getBody() {
        return this.body;
    }

}
