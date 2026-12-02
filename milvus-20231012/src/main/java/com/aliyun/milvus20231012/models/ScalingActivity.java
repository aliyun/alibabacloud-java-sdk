// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.milvus20231012.models;

import com.aliyun.tea.*;

public class ScalingActivity extends TeaModel {
    /**
     * <p>The types of components involved in the auto scaling activity.</p>
     * 
     * <strong>example:</strong>
     * <p>query</p>
     */
    @NameInMap("componentTypes")
    public String componentTypes;

    /**
     * <p>The detailed description of the auto scaling activity, which can be used to identify the cause when the activity fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Confilct with activity: asa-7f3a2c186c474eb7a6bb8432a394a620</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The end time of the auto scaling activity.</p>
     */
    @NameInMap("endTime")
    public String endTime;

    /**
     * <p>The ID of the Milvus instance.</p>
     * 
     * <strong>example:</strong>
     * <p>c-xxx</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>The type of the elastic scaling policy.</p>
     * 
     * <strong>example:</strong>
     * <p>AUTO</p>
     */
    @NameInMap("policyType")
    public String policyType;

    /**
     * <p>The ID of the elastic scaling activity.</p>
     * 
     * <strong>example:</strong>
     * <p>asa-7f3a2c186c474eb7a6bb8432a394a620</p>
     */
    @NameInMap("scalingActivityId")
    public String scalingActivityId;

    /**
     * <p>The execution status of the auto scaling activity.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESSFUL</p>
     */
    @NameInMap("scalingActivityState")
    public String scalingActivityState;

    /**
     * <p>The ID of the elastic scaling policy.</p>
     * 
     * <strong>example:</strong>
     * <p>asp-7f3a2c186c474eb7a6bb8432a394a620</p>
     */
    @NameInMap("scalingPolicyId")
    public String scalingPolicyId;

    /**
     * <p>The details of the elastic scaling rule.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;ruleId&quot;:&quot;asr-7f3a2c186c474eb7a6bb8432a394a620&quot;,&quot;ruleName&quot;:&quot;rule1&quot;,&quot;timeZone&quot;:&quot;Asia/Shanghai&quot;,&quot;cronStr&quot;:&quot;0 0 8 * * ?&quot;,&quot;startTime&quot;:1794182400000,&quot;endTime&quot;:1794268800000,&quot;adjustInfos&quot;:[{&quot;componentType&quot;:&quot;query&quot;,&quot;targetValue&quot;:2}],&quot;disabled&quot;:false}</p>
     */
    @NameInMap("scalingRuleDetail")
    public String scalingRuleDetail;

    /**
     * <p>The ID of the elastic scaling rule.</p>
     * 
     * <strong>example:</strong>
     * <p>asr-7f3a2c186c474eb7a6bb8432a394a620</p>
     */
    @NameInMap("scalingRuleId")
    public String scalingRuleId;

    /**
     * <p>The name of the rule that triggered the auto scaling activity.</p>
     * 
     * <strong>example:</strong>
     * <p>rule1</p>
     */
    @NameInMap("scalingRuleName")
    public String scalingRuleName;

    /**
     * <p>The start time of the auto scaling activity.</p>
     */
    @NameInMap("startTime")
    public String startTime;

    /**
     * <p>The time zone used by the elastic scaling rule.</p>
     * 
     * <strong>example:</strong>
     * <p>Asia/Shanghai</p>
     */
    @NameInMap("timeZone")
    public String timeZone;

    public static ScalingActivity build(java.util.Map<String, ?> map) throws Exception {
        ScalingActivity self = new ScalingActivity();
        return TeaModel.build(map, self);
    }

    public ScalingActivity setComponentTypes(String componentTypes) {
        this.componentTypes = componentTypes;
        return this;
    }
    public String getComponentTypes() {
        return this.componentTypes;
    }

    public ScalingActivity setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ScalingActivity setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public ScalingActivity setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ScalingActivity setPolicyType(String policyType) {
        this.policyType = policyType;
        return this;
    }
    public String getPolicyType() {
        return this.policyType;
    }

    public ScalingActivity setScalingActivityId(String scalingActivityId) {
        this.scalingActivityId = scalingActivityId;
        return this;
    }
    public String getScalingActivityId() {
        return this.scalingActivityId;
    }

    public ScalingActivity setScalingActivityState(String scalingActivityState) {
        this.scalingActivityState = scalingActivityState;
        return this;
    }
    public String getScalingActivityState() {
        return this.scalingActivityState;
    }

    public ScalingActivity setScalingPolicyId(String scalingPolicyId) {
        this.scalingPolicyId = scalingPolicyId;
        return this;
    }
    public String getScalingPolicyId() {
        return this.scalingPolicyId;
    }

    public ScalingActivity setScalingRuleDetail(String scalingRuleDetail) {
        this.scalingRuleDetail = scalingRuleDetail;
        return this;
    }
    public String getScalingRuleDetail() {
        return this.scalingRuleDetail;
    }

    public ScalingActivity setScalingRuleId(String scalingRuleId) {
        this.scalingRuleId = scalingRuleId;
        return this;
    }
    public String getScalingRuleId() {
        return this.scalingRuleId;
    }

    public ScalingActivity setScalingRuleName(String scalingRuleName) {
        this.scalingRuleName = scalingRuleName;
        return this;
    }
    public String getScalingRuleName() {
        return this.scalingRuleName;
    }

    public ScalingActivity setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public ScalingActivity setTimeZone(String timeZone) {
        this.timeZone = timeZone;
        return this;
    }
    public String getTimeZone() {
        return this.timeZone;
    }

}
