// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.kvcachestore20260617.models;

import com.aliyun.tea.*;

public class AddPoolEndpointServiceWhitelistUidsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AddPoolEndpointServiceWhitelistUidsResponseBody body;

    public static AddPoolEndpointServiceWhitelistUidsResponse build(java.util.Map<String, ?> map) throws Exception {
        AddPoolEndpointServiceWhitelistUidsResponse self = new AddPoolEndpointServiceWhitelistUidsResponse();
        return TeaModel.build(map, self);
    }

    public AddPoolEndpointServiceWhitelistUidsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AddPoolEndpointServiceWhitelistUidsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AddPoolEndpointServiceWhitelistUidsResponse setBody(AddPoolEndpointServiceWhitelistUidsResponseBody body) {
        this.body = body;
        return this;
    }
    public AddPoolEndpointServiceWhitelistUidsResponseBody getBody() {
        return this.body;
    }

}
