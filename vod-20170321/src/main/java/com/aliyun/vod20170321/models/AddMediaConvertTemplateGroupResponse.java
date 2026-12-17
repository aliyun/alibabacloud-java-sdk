// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vod20170321.models;

import com.aliyun.tea.*;

public class AddMediaConvertTemplateGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AddMediaConvertTemplateGroupResponseBody body;

    public static AddMediaConvertTemplateGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        AddMediaConvertTemplateGroupResponse self = new AddMediaConvertTemplateGroupResponse();
        return TeaModel.build(map, self);
    }

    public AddMediaConvertTemplateGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AddMediaConvertTemplateGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AddMediaConvertTemplateGroupResponse setBody(AddMediaConvertTemplateGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public AddMediaConvertTemplateGroupResponseBody getBody() {
        return this.body;
    }

}
