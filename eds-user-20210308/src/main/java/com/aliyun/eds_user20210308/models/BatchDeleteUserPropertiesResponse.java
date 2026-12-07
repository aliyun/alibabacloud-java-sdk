// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class BatchDeleteUserPropertiesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public BatchDeleteUserPropertiesResponseBody body;

    public static BatchDeleteUserPropertiesResponse build(java.util.Map<String, ?> map) throws Exception {
        BatchDeleteUserPropertiesResponse self = new BatchDeleteUserPropertiesResponse();
        return TeaModel.build(map, self);
    }

    public BatchDeleteUserPropertiesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public BatchDeleteUserPropertiesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public BatchDeleteUserPropertiesResponse setBody(BatchDeleteUserPropertiesResponseBody body) {
        this.body = body;
        return this;
    }
    public BatchDeleteUserPropertiesResponseBody getBody() {
        return this.body;
    }

}
