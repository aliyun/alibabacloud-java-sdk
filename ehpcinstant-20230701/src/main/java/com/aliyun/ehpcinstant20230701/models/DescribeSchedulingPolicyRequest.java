// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class DescribeSchedulingPolicyRequest extends TeaModel {
    /**
     * <p>The ID of the scheduling policy.</p>
     * 
     * <strong>example:</strong>
     * <p>policy-xxxx</p>
     */
    @NameInMap("SchedulingPolicyId")
    public String schedulingPolicyId;

    public static DescribeSchedulingPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSchedulingPolicyRequest self = new DescribeSchedulingPolicyRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSchedulingPolicyRequest setSchedulingPolicyId(String schedulingPolicyId) {
        this.schedulingPolicyId = schedulingPolicyId;
        return this;
    }
    public String getSchedulingPolicyId() {
        return this.schedulingPolicyId;
    }

}
