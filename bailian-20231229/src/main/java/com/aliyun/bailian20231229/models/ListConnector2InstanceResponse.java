// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bailian20231229.models;

import com.aliyun.tea.*;

public class ListConnector2InstanceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListConnector2InstanceResponseBody body;

    public static ListConnector2InstanceResponse build(java.util.Map<String, ?> map) throws Exception {
        ListConnector2InstanceResponse self = new ListConnector2InstanceResponse();
        return TeaModel.build(map, self);
    }

    public ListConnector2InstanceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListConnector2InstanceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListConnector2InstanceResponse setBody(ListConnector2InstanceResponseBody body) {
        this.body = body;
        return this;
    }
    public ListConnector2InstanceResponseBody getBody() {
        return this.body;
    }

}
