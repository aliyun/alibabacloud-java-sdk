// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class CostNodeGroupConfig extends TeaModel {
    /**
     * <p>The list of instance types.</p>
     */
    @NameInMap("InstanceTypes")
    public java.util.List<CostInstanceType> instanceTypes;

    /**
     * <p>The maximum number of nodes allowed.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaximalNodeCount")
    public Integer maximalNodeCount;

    /**
     * <p>The minimum number of nodes allowed.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("MinimalNodeCount")
    public Integer minimalNodeCount;

    /**
     * <p>The number of nodes.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("NodeCount")
    public Integer nodeCount;

    /**
     * <p>The name of the node group.</p>
     * 
     * <strong>example:</strong>
     * <p>master-1-1</p>
     */
    @NameInMap("NodeGroupName")
    public String nodeGroupName;

    /**
     * <p>The node group type. Valid values:</p>
     * <ul>
     * <li>MASTER: management node group.</li>
     * <li>CORE: storage node group.</li>
     * <li>TASK: compute node group.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CORE</p>
     */
    @NameInMap("NodeGroupType")
    public String nodeGroupType;

    /**
     * <p>The billing method.</p>
     * 
     * <strong>example:</strong>
     * <p>PayAsYouGo</p>
     */
    @NameInMap("PaymentType")
    public String paymentType;

    public static CostNodeGroupConfig build(java.util.Map<String, ?> map) throws Exception {
        CostNodeGroupConfig self = new CostNodeGroupConfig();
        return TeaModel.build(map, self);
    }

    public CostNodeGroupConfig setInstanceTypes(java.util.List<CostInstanceType> instanceTypes) {
        this.instanceTypes = instanceTypes;
        return this;
    }
    public java.util.List<CostInstanceType> getInstanceTypes() {
        return this.instanceTypes;
    }

    public CostNodeGroupConfig setMaximalNodeCount(Integer maximalNodeCount) {
        this.maximalNodeCount = maximalNodeCount;
        return this;
    }
    public Integer getMaximalNodeCount() {
        return this.maximalNodeCount;
    }

    public CostNodeGroupConfig setMinimalNodeCount(Integer minimalNodeCount) {
        this.minimalNodeCount = minimalNodeCount;
        return this;
    }
    public Integer getMinimalNodeCount() {
        return this.minimalNodeCount;
    }

    public CostNodeGroupConfig setNodeCount(Integer nodeCount) {
        this.nodeCount = nodeCount;
        return this;
    }
    public Integer getNodeCount() {
        return this.nodeCount;
    }

    public CostNodeGroupConfig setNodeGroupName(String nodeGroupName) {
        this.nodeGroupName = nodeGroupName;
        return this;
    }
    public String getNodeGroupName() {
        return this.nodeGroupName;
    }

    public CostNodeGroupConfig setNodeGroupType(String nodeGroupType) {
        this.nodeGroupType = nodeGroupType;
        return this;
    }
    public String getNodeGroupType() {
        return this.nodeGroupType;
    }

    public CostNodeGroupConfig setPaymentType(String paymentType) {
        this.paymentType = paymentType;
        return this;
    }
    public String getPaymentType() {
        return this.paymentType;
    }

}
