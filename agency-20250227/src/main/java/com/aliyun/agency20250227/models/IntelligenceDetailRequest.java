// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class IntelligenceDetailRequest extends TeaModel {
    /**
     * <p>The ID of the intelligence group.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>18912</p>
     */
    @NameInMap("GroupId")
    public Long groupId;

    public static IntelligenceDetailRequest build(java.util.Map<String, ?> map) throws Exception {
        IntelligenceDetailRequest self = new IntelligenceDetailRequest();
        return TeaModel.build(map, self);
    }

    public IntelligenceDetailRequest setGroupId(Long groupId) {
        this.groupId = groupId;
        return this;
    }
    public Long getGroupId() {
        return this.groupId;
    }

}
