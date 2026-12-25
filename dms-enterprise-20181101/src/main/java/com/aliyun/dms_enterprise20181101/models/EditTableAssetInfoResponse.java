// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class EditTableAssetInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EditTableAssetInfoResponseBody body;

    public static EditTableAssetInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        EditTableAssetInfoResponse self = new EditTableAssetInfoResponse();
        return TeaModel.build(map, self);
    }

    public EditTableAssetInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EditTableAssetInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EditTableAssetInfoResponse setBody(EditTableAssetInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public EditTableAssetInfoResponseBody getBody() {
        return this.body;
    }

}
