// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class ScalingPolicy extends TeaModel {
    /**
     * <p>The cluster ID.</p>
     * 
     * <strong>example:</strong>
     * <p>c-b933c5aac8fe****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The constraints on the minimum and maximum number of nodes in the node group.</p>
     */
    @NameInMap("Constraints")
    public ManagedScalingConstraints constraints;

    /**
     * <p>Specifies whether it is enabled.</p>
     */
    @NameInMap("Disabled")
    public Boolean disabled;

    /**
     * <p>The node group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>ng-869471354ecd****</p>
     */
    @NameInMap("NodeGroupId")
    public String nodeGroupId;

    /**
     * <p>The node group name.</p>
     * 
     * <strong>example:</strong>
     * <p>core-1</p>
     */
    @NameInMap("NodeGroupName")
    public String nodeGroupName;

    /**
     * <p>The elastic scaling policy ID.</p>
     * 
     * <strong>example:</strong>
     * <p>asp-asduwe23znl***</p>
     */
    @NameInMap("ScalingPolicyId")
    public String scalingPolicyId;

    /**
     * <p>The elastic scaling type.</p>
     * 
     * <strong>example:</strong>
     * <p>AUTO / MANAGED</p>
     */
    @NameInMap("ScalingPolicyType")
    public String scalingPolicyType;

    /**
     * <p>The elastic scaling rules.</p>
     */
    @NameInMap("ScalingRules")
    public java.util.List<ScalingRule> scalingRules;

    public static ScalingPolicy build(java.util.Map<String, ?> map) throws Exception {
        ScalingPolicy self = new ScalingPolicy();
        return TeaModel.build(map, self);
    }

    public ScalingPolicy setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public ScalingPolicy setConstraints(ManagedScalingConstraints constraints) {
        this.constraints = constraints;
        return this;
    }
    public ManagedScalingConstraints getConstraints() {
        return this.constraints;
    }

    public ScalingPolicy setDisabled(Boolean disabled) {
        this.disabled = disabled;
        return this;
    }
    public Boolean getDisabled() {
        return this.disabled;
    }

    public ScalingPolicy setNodeGroupId(String nodeGroupId) {
        this.nodeGroupId = nodeGroupId;
        return this;
    }
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    public ScalingPolicy setNodeGroupName(String nodeGroupName) {
        this.nodeGroupName = nodeGroupName;
        return this;
    }
    public String getNodeGroupName() {
        return this.nodeGroupName;
    }

    public ScalingPolicy setScalingPolicyId(String scalingPolicyId) {
        this.scalingPolicyId = scalingPolicyId;
        return this;
    }
    public String getScalingPolicyId() {
        return this.scalingPolicyId;
    }

    public ScalingPolicy setScalingPolicyType(String scalingPolicyType) {
        this.scalingPolicyType = scalingPolicyType;
        return this;
    }
    public String getScalingPolicyType() {
        return this.scalingPolicyType;
    }

    public ScalingPolicy setScalingRules(java.util.List<ScalingRule> scalingRules) {
        this.scalingRules = scalingRules;
        return this;
    }
    public java.util.List<ScalingRule> getScalingRules() {
        return this.scalingRules;
    }

}
