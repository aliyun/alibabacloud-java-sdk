// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListSiteMonitorsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListSiteMonitorsResponseBody body;

    public static ListSiteMonitorsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListSiteMonitorsResponse self = new ListSiteMonitorsResponse();
        return TeaModel.build(map, self);
    }

    public ListSiteMonitorsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListSiteMonitorsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListSiteMonitorsResponse setBody(ListSiteMonitorsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListSiteMonitorsResponseBody getBody() {
        return this.body;
    }

}
