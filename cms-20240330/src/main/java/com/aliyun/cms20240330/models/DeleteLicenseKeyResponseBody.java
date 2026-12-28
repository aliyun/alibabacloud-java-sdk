// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteLicenseKeyResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>12345678-1234-4ABC-8DEF-1234567890AB</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DeleteLicenseKeyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteLicenseKeyResponseBody self = new DeleteLicenseKeyResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteLicenseKeyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
