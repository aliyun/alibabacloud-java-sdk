// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class DeleteSchedulingPolicyRequest extends TeaModel {
    /**
     * <p>The ID of the scheduling policy.</p>
     * 
     * <strong>example:</strong>
     * <p>policy-xxxx</p>
     */
    @NameInMap("SchedulingPolicyId")
    public String schedulingPolicyId;

    public static DeleteSchedulingPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteSchedulingPolicyRequest self = new DeleteSchedulingPolicyRequest();
        return TeaModel.build(map, self);
    }

    public DeleteSchedulingPolicyRequest setSchedulingPolicyId(String schedulingPolicyId) {
        this.schedulingPolicyId = schedulingPolicyId;
        return this;
    }
    public String getSchedulingPolicyId() {
        return this.schedulingPolicyId;
    }

}
