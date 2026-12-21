// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListIntegrationPolicyResourcesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListIntegrationPolicyResourcesResponseBody body;

    public static ListIntegrationPolicyResourcesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListIntegrationPolicyResourcesResponse self = new ListIntegrationPolicyResourcesResponse();
        return TeaModel.build(map, self);
    }

    public ListIntegrationPolicyResourcesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListIntegrationPolicyResourcesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListIntegrationPolicyResourcesResponse setBody(ListIntegrationPolicyResourcesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListIntegrationPolicyResourcesResponseBody getBody() {
        return this.body;
    }

}
