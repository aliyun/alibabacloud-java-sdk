// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class IntelligenceProcessRecordsRequest extends TeaModel {
    /**
     * <p>The intelligence group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>12331</p>
     */
    @NameInMap("GroupId")
    public Long groupId;

    public static IntelligenceProcessRecordsRequest build(java.util.Map<String, ?> map) throws Exception {
        IntelligenceProcessRecordsRequest self = new IntelligenceProcessRecordsRequest();
        return TeaModel.build(map, self);
    }

    public IntelligenceProcessRecordsRequest setGroupId(Long groupId) {
        this.groupId = groupId;
        return this;
    }
    public Long getGroupId() {
        return this.groupId;
    }

}
