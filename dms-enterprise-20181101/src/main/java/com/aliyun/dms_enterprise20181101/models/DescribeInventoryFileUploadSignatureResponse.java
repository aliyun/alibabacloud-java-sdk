// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class DescribeInventoryFileUploadSignatureResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeInventoryFileUploadSignatureResponseBody body;

    public static DescribeInventoryFileUploadSignatureResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeInventoryFileUploadSignatureResponse self = new DescribeInventoryFileUploadSignatureResponse();
        return TeaModel.build(map, self);
    }

    public DescribeInventoryFileUploadSignatureResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeInventoryFileUploadSignatureResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeInventoryFileUploadSignatureResponse setBody(DescribeInventoryFileUploadSignatureResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeInventoryFileUploadSignatureResponseBody getBody() {
        return this.body;
    }

}
