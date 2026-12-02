// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class CreateNetworkMappingResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateNetworkMappingResponseBody body;

    public static CreateNetworkMappingResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateNetworkMappingResponse self = new CreateNetworkMappingResponse();
        return TeaModel.build(map, self);
    }

    public CreateNetworkMappingResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateNetworkMappingResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateNetworkMappingResponse setBody(CreateNetworkMappingResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateNetworkMappingResponseBody getBody() {
        return this.body;
    }

}
