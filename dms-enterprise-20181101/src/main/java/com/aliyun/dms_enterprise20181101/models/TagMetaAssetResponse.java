// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class TagMetaAssetResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TagMetaAssetResponseBody body;

    public static TagMetaAssetResponse build(java.util.Map<String, ?> map) throws Exception {
        TagMetaAssetResponse self = new TagMetaAssetResponse();
        return TeaModel.build(map, self);
    }

    public TagMetaAssetResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TagMetaAssetResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TagMetaAssetResponse setBody(TagMetaAssetResponseBody body) {
        this.body = body;
        return this;
    }
    public TagMetaAssetResponseBody getBody() {
        return this.body;
    }

}
