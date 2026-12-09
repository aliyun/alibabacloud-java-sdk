// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class CreateSchedulingPolicyRequest extends TeaModel {
    /**
     * <p>The inventory allocation policy.</p>
     * 
     * <strong>example:</strong>
     * <p>sequential</p>
     */
    @NameInMap("AllocationPolicy")
    public String allocationPolicy;

    /**
     * <p>The scheduling policy name.</p>
     * 
     * <strong>example:</strong>
     * <p>policy1</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The timeout period for job queuing, in minutes.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TimeOut")
    public Integer timeOut;

    public static CreateSchedulingPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSchedulingPolicyRequest self = new CreateSchedulingPolicyRequest();
        return TeaModel.build(map, self);
    }

    public CreateSchedulingPolicyRequest setAllocationPolicy(String allocationPolicy) {
        this.allocationPolicy = allocationPolicy;
        return this;
    }
    public String getAllocationPolicy() {
        return this.allocationPolicy;
    }

    public CreateSchedulingPolicyRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateSchedulingPolicyRequest setTimeOut(Integer timeOut) {
        this.timeOut = timeOut;
        return this;
    }
    public Integer getTimeOut() {
        return this.timeOut;
    }

}
