// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727.models;

import com.aliyun.tea.*;

public class DescribeAttackProtectionCountRequest extends TeaModel {
    /**
     * <p>The type of agent to retrieve.</p>
     * 
     * <strong>example:</strong>
     * <p>sas</p>
     */
    @NameInMap("AgentType")
    public String agentType;

    /**
     * <p>The end time of the query, specified as a UNIX timestamp in seconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1796016150</p>
     */
    @NameInMap("EndTimestamp")
    public Integer endTimestamp;

    /**
     * <p>The start time of the query, specified as a UNIX timestamp in seconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1796012550</p>
     */
    @NameInMap("StartTimestamp")
    public Integer startTimestamp;

    public static DescribeAttackProtectionCountRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAttackProtectionCountRequest self = new DescribeAttackProtectionCountRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAttackProtectionCountRequest setAgentType(String agentType) {
        this.agentType = agentType;
        return this;
    }
    public String getAgentType() {
        return this.agentType;
    }

    public DescribeAttackProtectionCountRequest setEndTimestamp(Integer endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }
    public Integer getEndTimestamp() {
        return this.endTimestamp;
    }

    public DescribeAttackProtectionCountRequest setStartTimestamp(Integer startTimestamp) {
        this.startTimestamp = startTimestamp;
        return this;
    }
    public Integer getStartTimestamp() {
        return this.startTimestamp;
    }

}
