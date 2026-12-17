// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vod20170321.models;

import com.aliyun.tea.*;

public class DeleteMediaConvertTemplateGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteMediaConvertTemplateGroupResponseBody body;

    public static DeleteMediaConvertTemplateGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteMediaConvertTemplateGroupResponse self = new DeleteMediaConvertTemplateGroupResponse();
        return TeaModel.build(map, self);
    }

    public DeleteMediaConvertTemplateGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteMediaConvertTemplateGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteMediaConvertTemplateGroupResponse setBody(DeleteMediaConvertTemplateGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteMediaConvertTemplateGroupResponseBody getBody() {
        return this.body;
    }

}
