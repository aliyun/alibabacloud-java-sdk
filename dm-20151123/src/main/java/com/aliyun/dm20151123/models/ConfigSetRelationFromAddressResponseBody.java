// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class ConfigSetRelationFromAddressResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>136A0B50-E202-5C4F-8761-5E174C98F3B9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Result")
    public Boolean result;

    public static ConfigSetRelationFromAddressResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ConfigSetRelationFromAddressResponseBody self = new ConfigSetRelationFromAddressResponseBody();
        return TeaModel.build(map, self);
    }

    public ConfigSetRelationFromAddressResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ConfigSetRelationFromAddressResponseBody setResult(Boolean result) {
        this.result = result;
        return this;
    }
    public Boolean getResult() {
        return this.result;
    }

}
