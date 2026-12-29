// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class ModifyDiskPoolAttributeResponseBody extends TeaModel {
    /**
     * <p>The request ID. This ID is returned regardless of whether the API call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>17EE62D8-064E-5404-8B0D-72122478****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ModifyDiskPoolAttributeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ModifyDiskPoolAttributeResponseBody self = new ModifyDiskPoolAttributeResponseBody();
        return TeaModel.build(map, self);
    }

    public ModifyDiskPoolAttributeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
