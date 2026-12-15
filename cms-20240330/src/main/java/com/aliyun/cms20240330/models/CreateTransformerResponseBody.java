// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateTransformerResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>8FDE2569-626B-5176-9844-28877A*****</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The ID of the created event processing flow.</p>
     * 
     * <strong>example:</strong>
     * <p>1123123123123</p>
     */
    @NameInMap("transformerId")
    public String transformerId;

    public static CreateTransformerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateTransformerResponseBody self = new CreateTransformerResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateTransformerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateTransformerResponseBody setTransformerId(String transformerId) {
        this.transformerId = transformerId;
        return this;
    }
    public String getTransformerId() {
        return this.transformerId;
    }

}
