// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class UpdateOnlineDDLParamsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateOnlineDDLParamsResponseBody body;

    public static UpdateOnlineDDLParamsResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateOnlineDDLParamsResponse self = new UpdateOnlineDDLParamsResponse();
        return TeaModel.build(map, self);
    }

    public UpdateOnlineDDLParamsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateOnlineDDLParamsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateOnlineDDLParamsResponse setBody(UpdateOnlineDDLParamsResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateOnlineDDLParamsResponseBody getBody() {
        return this.body;
    }

}
