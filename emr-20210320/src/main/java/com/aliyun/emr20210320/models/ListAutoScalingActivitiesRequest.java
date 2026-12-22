// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class ListAutoScalingActivitiesRequest extends TeaModel {
    /**
     * <p>The cluster ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>c-b933c5aac8fe****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The end timestamp for querying the creation time of scaling activities. Unit: milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1639718634819</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The billing types of the instances. Valid values:</p>
     * <ul>
     * <li>ONDEMAND: Pay-as-you-go instance.</li>
     * <li>SPOT: Spot instance.
     * Default value: null, which indicates all types.
     * Example: [&quot;ONDEMAND&quot;, &quot;SPOT&quot;]</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[&quot;ONDEMAND&quot;]</p>
     */
    @NameInMap("InstanceChargeTypes")
    public java.util.List<String> instanceChargeTypes;

    /**
     * <p>The maximum number of records to return in a single request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token that specifies the starting position for the query.</p>
     * 
     * <strong>example:</strong>
     * <p>DD6B1B2A-5837-5237-ABE4-FF0C89568980</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The node group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>ng-869471354ecd****</p>
     */
    @NameInMap("NodeGroupId")
    public String nodeGroupId;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The states of the scaling activities. The number of array elements N ranges from 1 to 20.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;REJECTED&quot;,&quot;SUCCESSFUL&quot;]</p>
     */
    @NameInMap("ScalingActivityStates")
    public java.util.List<String> scalingActivityStates;

    /**
     * <p>The type of the scaling activity. Valid values:</p>
     * <ul>
     * <li>SCALE_OUT: Scale-out.</li>
     * <li>SCALE_IN: Scale-in.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SCALE_IN</p>
     */
    @NameInMap("ScalingActivityType")
    public String scalingActivityType;

    /**
     * <p>The elastic policy type.</p>
     * 
     * <strong>example:</strong>
     * <p>MANAGED</p>
     */
    @NameInMap("ScalingPolicyType")
    public String scalingPolicyType;

    /**
     * <p>The name of the scaling rule.</p>
     * 
     * <strong>example:</strong>
     * <p>scale-out-by-memroy</p>
     */
    @NameInMap("ScalingRuleName")
    public String scalingRuleName;

    /**
     * <p>The start timestamp for querying the creation time of scaling activities. Unit: milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1639714634819</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    public static ListAutoScalingActivitiesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAutoScalingActivitiesRequest self = new ListAutoScalingActivitiesRequest();
        return TeaModel.build(map, self);
    }

    public ListAutoScalingActivitiesRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public ListAutoScalingActivitiesRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public ListAutoScalingActivitiesRequest setInstanceChargeTypes(java.util.List<String> instanceChargeTypes) {
        this.instanceChargeTypes = instanceChargeTypes;
        return this;
    }
    public java.util.List<String> getInstanceChargeTypes() {
        return this.instanceChargeTypes;
    }

    public ListAutoScalingActivitiesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAutoScalingActivitiesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAutoScalingActivitiesRequest setNodeGroupId(String nodeGroupId) {
        this.nodeGroupId = nodeGroupId;
        return this;
    }
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    public ListAutoScalingActivitiesRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListAutoScalingActivitiesRequest setScalingActivityStates(java.util.List<String> scalingActivityStates) {
        this.scalingActivityStates = scalingActivityStates;
        return this;
    }
    public java.util.List<String> getScalingActivityStates() {
        return this.scalingActivityStates;
    }

    public ListAutoScalingActivitiesRequest setScalingActivityType(String scalingActivityType) {
        this.scalingActivityType = scalingActivityType;
        return this;
    }
    public String getScalingActivityType() {
        return this.scalingActivityType;
    }

    public ListAutoScalingActivitiesRequest setScalingPolicyType(String scalingPolicyType) {
        this.scalingPolicyType = scalingPolicyType;
        return this;
    }
    public String getScalingPolicyType() {
        return this.scalingPolicyType;
    }

    public ListAutoScalingActivitiesRequest setScalingRuleName(String scalingRuleName) {
        this.scalingRuleName = scalingRuleName;
        return this;
    }
    public String getScalingRuleName() {
        return this.scalingRuleName;
    }

    public ListAutoScalingActivitiesRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
