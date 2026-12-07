// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class SetUserPropertiesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SetUserPropertiesResponseBody body;

    public static SetUserPropertiesResponse build(java.util.Map<String, ?> map) throws Exception {
        SetUserPropertiesResponse self = new SetUserPropertiesResponse();
        return TeaModel.build(map, self);
    }

    public SetUserPropertiesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SetUserPropertiesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SetUserPropertiesResponse setBody(SetUserPropertiesResponseBody body) {
        this.body = body;
        return this;
    }
    public SetUserPropertiesResponseBody getBody() {
        return this.body;
    }

}
