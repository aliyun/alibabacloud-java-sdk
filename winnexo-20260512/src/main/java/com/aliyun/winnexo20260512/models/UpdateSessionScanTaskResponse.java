// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class UpdateSessionScanTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateSessionScanTaskResponseBody body;

    public static UpdateSessionScanTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateSessionScanTaskResponse self = new UpdateSessionScanTaskResponse();
        return TeaModel.build(map, self);
    }

    public UpdateSessionScanTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateSessionScanTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateSessionScanTaskResponse setBody(UpdateSessionScanTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateSessionScanTaskResponseBody getBody() {
        return this.body;
    }

}
