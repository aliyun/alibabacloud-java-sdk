// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateLicenseKeyResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>12345678-1234-4ABC-8DEF-1234567890AB</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static CreateLicenseKeyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateLicenseKeyResponseBody self = new CreateLicenseKeyResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateLicenseKeyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
