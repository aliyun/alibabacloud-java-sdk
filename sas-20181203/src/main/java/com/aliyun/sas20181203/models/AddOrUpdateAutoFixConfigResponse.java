// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class AddOrUpdateAutoFixConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AddOrUpdateAutoFixConfigResponseBody body;

    public static AddOrUpdateAutoFixConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        AddOrUpdateAutoFixConfigResponse self = new AddOrUpdateAutoFixConfigResponse();
        return TeaModel.build(map, self);
    }

    public AddOrUpdateAutoFixConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AddOrUpdateAutoFixConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AddOrUpdateAutoFixConfigResponse setBody(AddOrUpdateAutoFixConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public AddOrUpdateAutoFixConfigResponseBody getBody() {
        return this.body;
    }

}
