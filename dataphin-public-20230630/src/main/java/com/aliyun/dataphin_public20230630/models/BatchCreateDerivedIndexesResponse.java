// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class BatchCreateDerivedIndexesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public BatchCreateDerivedIndexesResponseBody body;

    public static BatchCreateDerivedIndexesResponse build(java.util.Map<String, ?> map) throws Exception {
        BatchCreateDerivedIndexesResponse self = new BatchCreateDerivedIndexesResponse();
        return TeaModel.build(map, self);
    }

    public BatchCreateDerivedIndexesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public BatchCreateDerivedIndexesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public BatchCreateDerivedIndexesResponse setBody(BatchCreateDerivedIndexesResponseBody body) {
        this.body = body;
        return this;
    }
    public BatchCreateDerivedIndexesResponseBody getBody() {
        return this.body;
    }

}
