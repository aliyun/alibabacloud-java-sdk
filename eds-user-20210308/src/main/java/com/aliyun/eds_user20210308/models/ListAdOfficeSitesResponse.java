// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class ListAdOfficeSitesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAdOfficeSitesResponseBody body;

    public static ListAdOfficeSitesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAdOfficeSitesResponse self = new ListAdOfficeSitesResponse();
        return TeaModel.build(map, self);
    }

    public ListAdOfficeSitesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAdOfficeSitesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAdOfficeSitesResponse setBody(ListAdOfficeSitesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAdOfficeSitesResponseBody getBody() {
        return this.body;
    }

}
