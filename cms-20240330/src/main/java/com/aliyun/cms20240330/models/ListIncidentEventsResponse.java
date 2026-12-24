// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListIncidentEventsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListIncidentEventsResponseBody body;

    public static ListIncidentEventsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentEventsResponse self = new ListIncidentEventsResponse();
        return TeaModel.build(map, self);
    }

    public ListIncidentEventsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListIncidentEventsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListIncidentEventsResponse setBody(ListIncidentEventsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListIncidentEventsResponseBody getBody() {
        return this.body;
    }

}
