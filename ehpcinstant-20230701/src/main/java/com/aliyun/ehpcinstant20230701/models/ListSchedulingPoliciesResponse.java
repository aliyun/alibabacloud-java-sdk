// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class ListSchedulingPoliciesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListSchedulingPoliciesResponseBody body;

    public static ListSchedulingPoliciesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListSchedulingPoliciesResponse self = new ListSchedulingPoliciesResponse();
        return TeaModel.build(map, self);
    }

    public ListSchedulingPoliciesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListSchedulingPoliciesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListSchedulingPoliciesResponse setBody(ListSchedulingPoliciesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListSchedulingPoliciesResponseBody getBody() {
        return this.body;
    }

}
