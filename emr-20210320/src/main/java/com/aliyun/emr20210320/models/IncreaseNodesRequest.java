// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class IncreaseNodesRequest extends TeaModel {
    /**
     * <p>The application configurations. The value of N (the number of array elements) ranges from 1 to 1000.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;ApplicationName&quot;:&quot;HDFS&quot;,&quot;ConfigFileName&quot;:&quot;hdfs-site.xml&quot;,&quot;ConfigItemKey&quot;:&quot;dfs.namenode.checkpoint.period&quot;,&quot;ConfigItemValue&quot;:&quot;3600s&quot;}]</p>
     */
    @NameInMap("ApplicationConfigs")
    public java.util.List<ApplicationConfig> applicationConfigs;

    /**
     * <p>Specifies whether to enable automatic payment for the order involved in this scale-out operation. This parameter takes effect only when the PaymentType parameter of the node group is set to Subscription. Valid values:</p>
     * <ul>
     * <li>true: Enables automatic payment for the order involved in this operation.</li>
     * <li>false: Disables automatic payment for the order involved in this operation.</li>
     * </ul>
     * <p>Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoPayOrder")
    public Boolean autoPayOrder;

    /**
     * <p>Specifies whether to enable auto-renewal for the nodes added in this scale-out operation. Default value: false. Valid values:</p>
     * <ul>
     * <li>true: Enables auto-renewal.</li>
     * <li>false: Disables auto-renewal.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoRenew")
    public Boolean autoRenew;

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
     * <p>The number of nodes. The number of incremental nodes for this scale-out operation. Valid values: 1 to 500.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("IncreaseNodeCount")
    public Integer increaseNodeCount;

    /**
     * <p>The minimum number of nodes accepted for this scale-out operation. Valid values: 1 to 500.</p>
     * <ul>
     * <li>If this parameter is specified and the ECS inventory is less than the value of IncreaseNodeCount, the scale-out process attempts to create the number of nodes specified by MinIncreaseNodeCount, and the process status is displayed as partially successful PARTIAL_COMPLETED.</li>
     * <li>If this parameter is not specified and the ECS inventory is less than the value of IncreaseNodeCount, the scale-out process fails and the status is displayed as failed FAILED.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MinIncreaseNodeCount")
    public Integer minIncreaseNodeCount;

    /**
     * <p>The node group ID. The target node group to scale out.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ng-869471354ecd****</p>
     */
    @NameInMap("NodeGroupId")
    public String nodeGroupId;

    /**
     * <p>The payment duration. When the PaymentDurationUnit parameter is set to Month, valid values are 1, 2, 3, 4, 5, 6, 7, 8, 9, 12, 24, 36, 48, and 60.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("PaymentDuration")
    public Integer paymentDuration;

    /**
     * <p>The unit of the payment duration. Valid values:</p>
     * <ul>
     * <li>Month: Month.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Month</p>
     */
    @NameInMap("PaymentDurationUnit")
    public String paymentDurationUnit;

    /**
     * <p>The list of coupons.</p>
     */
    @NameInMap("Promotions")
    public java.util.List<Promotion> promotions;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static IncreaseNodesRequest build(java.util.Map<String, ?> map) throws Exception {
        IncreaseNodesRequest self = new IncreaseNodesRequest();
        return TeaModel.build(map, self);
    }

    public IncreaseNodesRequest setApplicationConfigs(java.util.List<ApplicationConfig> applicationConfigs) {
        this.applicationConfigs = applicationConfigs;
        return this;
    }
    public java.util.List<ApplicationConfig> getApplicationConfigs() {
        return this.applicationConfigs;
    }

    public IncreaseNodesRequest setAutoPayOrder(Boolean autoPayOrder) {
        this.autoPayOrder = autoPayOrder;
        return this;
    }
    public Boolean getAutoPayOrder() {
        return this.autoPayOrder;
    }

    public IncreaseNodesRequest setAutoRenew(Boolean autoRenew) {
        this.autoRenew = autoRenew;
        return this;
    }
    public Boolean getAutoRenew() {
        return this.autoRenew;
    }

    public IncreaseNodesRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public IncreaseNodesRequest setIncreaseNodeCount(Integer increaseNodeCount) {
        this.increaseNodeCount = increaseNodeCount;
        return this;
    }
    public Integer getIncreaseNodeCount() {
        return this.increaseNodeCount;
    }

    public IncreaseNodesRequest setMinIncreaseNodeCount(Integer minIncreaseNodeCount) {
        this.minIncreaseNodeCount = minIncreaseNodeCount;
        return this;
    }
    public Integer getMinIncreaseNodeCount() {
        return this.minIncreaseNodeCount;
    }

    public IncreaseNodesRequest setNodeGroupId(String nodeGroupId) {
        this.nodeGroupId = nodeGroupId;
        return this;
    }
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    public IncreaseNodesRequest setPaymentDuration(Integer paymentDuration) {
        this.paymentDuration = paymentDuration;
        return this;
    }
    public Integer getPaymentDuration() {
        return this.paymentDuration;
    }

    public IncreaseNodesRequest setPaymentDurationUnit(String paymentDurationUnit) {
        this.paymentDurationUnit = paymentDurationUnit;
        return this;
    }
    public String getPaymentDurationUnit() {
        return this.paymentDurationUnit;
    }

    public IncreaseNodesRequest setPromotions(java.util.List<Promotion> promotions) {
        this.promotions = promotions;
        return this;
    }
    public java.util.List<Promotion> getPromotions() {
        return this.promotions;
    }

    public IncreaseNodesRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
