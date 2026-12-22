// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class DescribeSchedulingPolicyResponseBody extends TeaModel {
    /**
     * <p>The inventory allocation policy.</p>
     * 
     * <strong>example:</strong>
     * <p>sequential</p>
     */
    @NameInMap("AllocationPolicy")
    public String allocationPolicy;

    /**
     * <p>The creation time.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-04-17 13:38:37</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    /**
     * <p>The name of the scheduling policy.</p>
     * 
     * <strong>example:</strong>
     * <p>policy1</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>04F0F334-1335-436C-A1D7-6C044FE73368</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the scheduling policy.</p>
     * 
     * <strong>example:</strong>
     * <p>policy-xxxx</p>
     */
    @NameInMap("SchedulingPolicyId")
    public String schedulingPolicyId;

    /**
     * <p>The job queue timeout period, in minutes.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TimeOut")
    public Integer timeOut;

    public static DescribeSchedulingPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSchedulingPolicyResponseBody self = new DescribeSchedulingPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSchedulingPolicyResponseBody setAllocationPolicy(String allocationPolicy) {
        this.allocationPolicy = allocationPolicy;
        return this;
    }
    public String getAllocationPolicy() {
        return this.allocationPolicy;
    }

    public DescribeSchedulingPolicyResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public DescribeSchedulingPolicyResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeSchedulingPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSchedulingPolicyResponseBody setSchedulingPolicyId(String schedulingPolicyId) {
        this.schedulingPolicyId = schedulingPolicyId;
        return this;
    }
    public String getSchedulingPolicyId() {
        return this.schedulingPolicyId;
    }

    public DescribeSchedulingPolicyResponseBody setTimeOut(Integer timeOut) {
        this.timeOut = timeOut;
        return this;
    }
    public Integer getTimeOut() {
        return this.timeOut;
    }

}
