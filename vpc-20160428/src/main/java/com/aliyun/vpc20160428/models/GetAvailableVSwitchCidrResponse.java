// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vpc20160428.models;

import com.aliyun.tea.*;

public class GetAvailableVSwitchCidrResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAvailableVSwitchCidrResponseBody body;

    public static GetAvailableVSwitchCidrResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAvailableVSwitchCidrResponse self = new GetAvailableVSwitchCidrResponse();
        return TeaModel.build(map, self);
    }

    public GetAvailableVSwitchCidrResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAvailableVSwitchCidrResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAvailableVSwitchCidrResponse setBody(GetAvailableVSwitchCidrResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAvailableVSwitchCidrResponseBody getBody() {
        return this.body;
    }

}
