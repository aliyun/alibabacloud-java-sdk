// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class ConfigSetCreateResponseBody extends TeaModel {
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
     * <p>019F5E66-965D-5803-A16D-286C254A4B6E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ConfigSetCreateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ConfigSetCreateResponseBody self = new ConfigSetCreateResponseBody();
        return TeaModel.build(map, self);
    }

    public ConfigSetCreateResponseBody setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public ConfigSetCreateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
