// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vod20170321.models;

import com.aliyun.tea.*;

public class GetMediaConvertTemplateGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetMediaConvertTemplateGroupResponseBody body;

    public static GetMediaConvertTemplateGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        GetMediaConvertTemplateGroupResponse self = new GetMediaConvertTemplateGroupResponse();
        return TeaModel.build(map, self);
    }

    public GetMediaConvertTemplateGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetMediaConvertTemplateGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetMediaConvertTemplateGroupResponse setBody(GetMediaConvertTemplateGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public GetMediaConvertTemplateGroupResponseBody getBody() {
        return this.body;
    }

}
