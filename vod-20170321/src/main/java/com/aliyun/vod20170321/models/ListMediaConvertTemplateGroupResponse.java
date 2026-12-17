// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vod20170321.models;

import com.aliyun.tea.*;

public class ListMediaConvertTemplateGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListMediaConvertTemplateGroupResponseBody body;

    public static ListMediaConvertTemplateGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        ListMediaConvertTemplateGroupResponse self = new ListMediaConvertTemplateGroupResponse();
        return TeaModel.build(map, self);
    }

    public ListMediaConvertTemplateGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListMediaConvertTemplateGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListMediaConvertTemplateGroupResponse setBody(ListMediaConvertTemplateGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public ListMediaConvertTemplateGroupResponseBody getBody() {
        return this.body;
    }

}
