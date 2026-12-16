// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListAssetSelectionTargetSupportStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAssetSelectionTargetSupportStatusResponseBody body;

    public static ListAssetSelectionTargetSupportStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAssetSelectionTargetSupportStatusResponse self = new ListAssetSelectionTargetSupportStatusResponse();
        return TeaModel.build(map, self);
    }

    public ListAssetSelectionTargetSupportStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAssetSelectionTargetSupportStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAssetSelectionTargetSupportStatusResponse setBody(ListAssetSelectionTargetSupportStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAssetSelectionTargetSupportStatusResponseBody getBody() {
        return this.body;
    }

}
