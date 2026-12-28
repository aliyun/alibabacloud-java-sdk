// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cbn20170912.models;

import com.aliyun.tea.*;

public class ListVpcRelatedTransitRouterAttachmentsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListVpcRelatedTransitRouterAttachmentsResponseBody body;

    public static ListVpcRelatedTransitRouterAttachmentsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListVpcRelatedTransitRouterAttachmentsResponse self = new ListVpcRelatedTransitRouterAttachmentsResponse();
        return TeaModel.build(map, self);
    }

    public ListVpcRelatedTransitRouterAttachmentsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListVpcRelatedTransitRouterAttachmentsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListVpcRelatedTransitRouterAttachmentsResponse setBody(ListVpcRelatedTransitRouterAttachmentsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListVpcRelatedTransitRouterAttachmentsResponseBody getBody() {
        return this.body;
    }

}
