// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListPluginSupportKernelStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListPluginSupportKernelStatusResponseBody body;

    public static ListPluginSupportKernelStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        ListPluginSupportKernelStatusResponse self = new ListPluginSupportKernelStatusResponse();
        return TeaModel.build(map, self);
    }

    public ListPluginSupportKernelStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListPluginSupportKernelStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListPluginSupportKernelStatusResponse setBody(ListPluginSupportKernelStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public ListPluginSupportKernelStatusResponseBody getBody() {
        return this.body;
    }

}
