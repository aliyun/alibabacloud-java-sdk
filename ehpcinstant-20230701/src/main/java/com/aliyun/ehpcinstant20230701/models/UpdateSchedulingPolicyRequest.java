// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class UpdateSchedulingPolicyRequest extends TeaModel {
    /**
     * <p>The inventory allocation policy.</p>
     * 
     * <strong>example:</strong>
     * <p>sequential</p>
     */
    @NameInMap("AllocationPolicy")
    public String allocationPolicy;

    /**
     * <p>The ID of the scheduling policy.</p>
     * 
     * <strong>example:</strong>
     * <p>policy-xxxx</p>
     */
    @NameInMap("SchedulingPolicyId")
    public String schedulingPolicyId;

    /**
     * <p>The timeout period for job queuing, in minutes.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TimeOut")
    public Integer timeOut;

    public static UpdateSchedulingPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSchedulingPolicyRequest self = new UpdateSchedulingPolicyRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSchedulingPolicyRequest setAllocationPolicy(String allocationPolicy) {
        this.allocationPolicy = allocationPolicy;
        return this;
    }
    public String getAllocationPolicy() {
        return this.allocationPolicy;
    }

    public UpdateSchedulingPolicyRequest setSchedulingPolicyId(String schedulingPolicyId) {
        this.schedulingPolicyId = schedulingPolicyId;
        return this;
    }
    public String getSchedulingPolicyId() {
        return this.schedulingPolicyId;
    }

    public UpdateSchedulingPolicyRequest setTimeOut(Integer timeOut) {
        this.timeOut = timeOut;
        return this;
    }
    public Integer getTimeOut() {
        return this.timeOut;
    }

}
