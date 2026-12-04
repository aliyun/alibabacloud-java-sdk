// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateNetworkLinkResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateNetworkLinkResponseBody body;

    public static CreateNetworkLinkResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateNetworkLinkResponse self = new CreateNetworkLinkResponse();
        return TeaModel.build(map, self);
    }

    public CreateNetworkLinkResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateNetworkLinkResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateNetworkLinkResponse setBody(CreateNetworkLinkResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateNetworkLinkResponseBody getBody() {
        return this.body;
    }

}
