// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class RefreshTableMetadataResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RefreshTableMetadataResponseBody body;

    public static RefreshTableMetadataResponse build(java.util.Map<String, ?> map) throws Exception {
        RefreshTableMetadataResponse self = new RefreshTableMetadataResponse();
        return TeaModel.build(map, self);
    }

    public RefreshTableMetadataResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RefreshTableMetadataResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RefreshTableMetadataResponse setBody(RefreshTableMetadataResponseBody body) {
        this.body = body;
        return this;
    }
    public RefreshTableMetadataResponseBody getBody() {
        return this.body;
    }

}
