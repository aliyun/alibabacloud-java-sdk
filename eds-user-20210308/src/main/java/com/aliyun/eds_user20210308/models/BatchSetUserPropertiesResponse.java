// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class BatchSetUserPropertiesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public BatchSetUserPropertiesResponseBody body;

    public static BatchSetUserPropertiesResponse build(java.util.Map<String, ?> map) throws Exception {
        BatchSetUserPropertiesResponse self = new BatchSetUserPropertiesResponse();
        return TeaModel.build(map, self);
    }

    public BatchSetUserPropertiesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public BatchSetUserPropertiesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public BatchSetUserPropertiesResponse setBody(BatchSetUserPropertiesResponseBody body) {
        this.body = body;
        return this;
    }
    public BatchSetUserPropertiesResponseBody getBody() {
        return this.body;
    }

}
