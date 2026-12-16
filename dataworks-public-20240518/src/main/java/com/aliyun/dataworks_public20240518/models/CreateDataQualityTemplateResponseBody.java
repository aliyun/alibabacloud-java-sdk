// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateDataQualityTemplateResponseBody extends TeaModel {
    /**
     * <p>The ID of the created rule template. If <code>identity</code> is specified in <code>Spec</code>, this identifier is returned. The format of a system-generated template ID is <code>USER_DEFINED:&lt;number&gt;</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>USER_DEFINED:2001</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0bc14115***159376359</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateDataQualityTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateDataQualityTemplateResponseBody self = new CreateDataQualityTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateDataQualityTemplateResponseBody setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public CreateDataQualityTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
