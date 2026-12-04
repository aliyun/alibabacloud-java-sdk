// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vpcipam20230228.models;

import com.aliyun.tea.*;

public class UpdateIpamResourceCidrResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>49A9DE56-B68C-5FFC-BC06-509D086F287C</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateIpamResourceCidrResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateIpamResourceCidrResponseBody self = new UpdateIpamResourceCidrResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateIpamResourceCidrResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
