// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class ConfigSetUpdateResponseBody extends TeaModel {
    /**
     * <p>The ID of the configuration set.</p>
     * 
     * <strong>example:</strong>
     * <p>a3xxxfee-f95e-459c-a15e-fd5xxxxxx1ba</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>01A17B27-D521-50DB-872A-2C4C786A304E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ConfigSetUpdateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ConfigSetUpdateResponseBody self = new ConfigSetUpdateResponseBody();
        return TeaModel.build(map, self);
    }

    public ConfigSetUpdateResponseBody setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public ConfigSetUpdateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
