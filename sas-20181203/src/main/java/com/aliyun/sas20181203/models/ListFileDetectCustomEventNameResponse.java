// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListFileDetectCustomEventNameResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListFileDetectCustomEventNameResponseBody body;

    public static ListFileDetectCustomEventNameResponse build(java.util.Map<String, ?> map) throws Exception {
        ListFileDetectCustomEventNameResponse self = new ListFileDetectCustomEventNameResponse();
        return TeaModel.build(map, self);
    }

    public ListFileDetectCustomEventNameResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListFileDetectCustomEventNameResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListFileDetectCustomEventNameResponse setBody(ListFileDetectCustomEventNameResponseBody body) {
        this.body = body;
        return this;
    }
    public ListFileDetectCustomEventNameResponseBody getBody() {
        return this.body;
    }

}
