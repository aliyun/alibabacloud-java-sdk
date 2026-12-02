// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DeleteNetworkMappingResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteNetworkMappingResponseBody body;

    public static DeleteNetworkMappingResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteNetworkMappingResponse self = new DeleteNetworkMappingResponse();
        return TeaModel.build(map, self);
    }

    public DeleteNetworkMappingResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteNetworkMappingResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteNetworkMappingResponse setBody(DeleteNetworkMappingResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteNetworkMappingResponseBody getBody() {
        return this.body;
    }

}
