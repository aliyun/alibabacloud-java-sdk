// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class UpdateGatewayElasticPolicyShrinkRequest extends TeaModel {
    /**
     * <p>The language of the response. A value of zh indicates Chinese, and a value of en indicates English. Default value: zh.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("AcceptLanguage")
    public String acceptLanguage;

    /**
     * <p>Specifies whether to enable auto scaling. This parameter is required. A value of true indicates that auto scaling is enabled or the policy is updated. A value of false indicates shutdown. After auto scaling is disabled, no automatic release is performed on existing elastic nodes, and they continue to incur charges.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Elastic")
    public Boolean elastic;

    /**
     * <p>The scaling method. This parameter is required when auto scaling is enabled. CronHPA indicates time-based scaling, and AutoHPA indicates load-based scaling.</p>
     * 
     * <strong>example:</strong>
     * <p>CronHPA</p>
     */
    @NameInMap("ElasticType")
    public String elasticType;

    /**
     * <p>The time periods during which automatic scale-in is allowed daily. This parameter is required when you use AutoHPA. You can configure 1 to 3 non-overlapping time periods, which cannot cover the entire day. Automatic scale-out is still allowed outside these time periods.</p>
     */
    @NameInMap("EnableScaleTimePolicyList")
    public String enableScaleTimePolicyListShrink;

    /**
     * <p>The unique ID of the target gateway. This parameter is required. You can view the ID in the cloud-native gateway list in the MSE console.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-1a2b3c4d5e6f****</p>
     */
    @NameInMap("GatewayUniqueId")
    public String gatewayUniqueId;

    /**
     * <p>Specifies the load watermark for scaling when you use AutoHPA. A value of true indicates that the warning watermark is used. A value of false indicates that the safe watermark is used.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("LoadWarningThreshold")
    public Boolean loadWarningThreshold;

    /**
     * <p>The maximum total number of nodes for the gateway when scaling based on load watermarks, including fixed nodes. This parameter is required when you use AutoHPA. The value must be greater than the number of fixed nodes. The default upper limit is twice the number of fixed nodes.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxReplica")
    public Integer maxReplica;

    /**
     * <p>The scheduled scaling policy executed daily based on UTC+8. This parameter is required when you use CronHPA. You can configure Settings for 1 to 3 time periods. Each period must be at least 2 hours long and can span across days. Time periods cannot overlap, and the start and end times cannot be duplicated. Commit the complete list of time periods when you update the policy.</p>
     */
    @NameInMap("TimePolicyList")
    public String timePolicyListShrink;

    public static UpdateGatewayElasticPolicyShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateGatewayElasticPolicyShrinkRequest self = new UpdateGatewayElasticPolicyShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateGatewayElasticPolicyShrinkRequest setAcceptLanguage(String acceptLanguage) {
        this.acceptLanguage = acceptLanguage;
        return this;
    }
    public String getAcceptLanguage() {
        return this.acceptLanguage;
    }

    public UpdateGatewayElasticPolicyShrinkRequest setElastic(Boolean elastic) {
        this.elastic = elastic;
        return this;
    }
    public Boolean getElastic() {
        return this.elastic;
    }

    public UpdateGatewayElasticPolicyShrinkRequest setElasticType(String elasticType) {
        this.elasticType = elasticType;
        return this;
    }
    public String getElasticType() {
        return this.elasticType;
    }

    public UpdateGatewayElasticPolicyShrinkRequest setEnableScaleTimePolicyListShrink(String enableScaleTimePolicyListShrink) {
        this.enableScaleTimePolicyListShrink = enableScaleTimePolicyListShrink;
        return this;
    }
    public String getEnableScaleTimePolicyListShrink() {
        return this.enableScaleTimePolicyListShrink;
    }

    public UpdateGatewayElasticPolicyShrinkRequest setGatewayUniqueId(String gatewayUniqueId) {
        this.gatewayUniqueId = gatewayUniqueId;
        return this;
    }
    public String getGatewayUniqueId() {
        return this.gatewayUniqueId;
    }

    public UpdateGatewayElasticPolicyShrinkRequest setLoadWarningThreshold(Boolean loadWarningThreshold) {
        this.loadWarningThreshold = loadWarningThreshold;
        return this;
    }
    public Boolean getLoadWarningThreshold() {
        return this.loadWarningThreshold;
    }

    public UpdateGatewayElasticPolicyShrinkRequest setMaxReplica(Integer maxReplica) {
        this.maxReplica = maxReplica;
        return this;
    }
    public Integer getMaxReplica() {
        return this.maxReplica;
    }

    public UpdateGatewayElasticPolicyShrinkRequest setTimePolicyListShrink(String timePolicyListShrink) {
        this.timePolicyListShrink = timePolicyListShrink;
        return this;
    }
    public String getTimePolicyListShrink() {
        return this.timePolicyListShrink;
    }

}
