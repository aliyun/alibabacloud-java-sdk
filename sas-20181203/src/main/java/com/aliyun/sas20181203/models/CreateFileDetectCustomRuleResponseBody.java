// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateFileDetectCustomRuleResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>381**</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <strong>example:</strong>
     * <p>1383B0DB-D5D6-4B0C-9E6B-75939C8E67FE</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateFileDetectCustomRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateFileDetectCustomRuleResponseBody self = new CreateFileDetectCustomRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateFileDetectCustomRuleResponseBody setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public CreateFileDetectCustomRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
