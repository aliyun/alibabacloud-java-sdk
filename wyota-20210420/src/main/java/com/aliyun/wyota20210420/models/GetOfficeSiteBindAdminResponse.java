// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class GetOfficeSiteBindAdminResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetOfficeSiteBindAdminResponseBody body;

    public static GetOfficeSiteBindAdminResponse build(java.util.Map<String, ?> map) throws Exception {
        GetOfficeSiteBindAdminResponse self = new GetOfficeSiteBindAdminResponse();
        return TeaModel.build(map, self);
    }

    public GetOfficeSiteBindAdminResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetOfficeSiteBindAdminResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetOfficeSiteBindAdminResponse setBody(GetOfficeSiteBindAdminResponseBody body) {
        this.body = body;
        return this;
    }
    public GetOfficeSiteBindAdminResponseBody getBody() {
        return this.body;
    }

}
