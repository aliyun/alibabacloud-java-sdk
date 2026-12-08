// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class GetSaasDataUnitUsageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSaasDataUnitUsageResponseBody body;

    public static GetSaasDataUnitUsageResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSaasDataUnitUsageResponse self = new GetSaasDataUnitUsageResponse();
        return TeaModel.build(map, self);
    }

    public GetSaasDataUnitUsageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSaasDataUnitUsageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSaasDataUnitUsageResponse setBody(GetSaasDataUnitUsageResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSaasDataUnitUsageResponseBody getBody() {
        return this.body;
    }

}
