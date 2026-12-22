// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class RunClusterShrinkRequest extends TeaModel {
    /**
     * <p>The application configurations. The array element count N ranges from 1 to 1000.</p>
     */
    @NameInMap("ApplicationConfigs")
    public String applicationConfigsShrink;

    /**
     * <p>The list of applications. The array element count N ranges from 1 to 100.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Applications")
    public String applicationsShrink;

    /**
     * <p>The bootstrap script array. The array element count N ranges from 1 to 10.</p>
     */
    @NameInMap("BootstrapScripts")
    public String bootstrapScriptsShrink;

    /**
     * <p>The client token for idempotence. Calls with the same client token return the same result, and a maximum of one cluster is created for the same client token.</p>
     * 
     * <strong>example:</strong>
     * <p>A7D960FA-6DBA-5E07-8746-A63E3E4D****</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The cluster name. The name must be 1 to 128 characters in length. It must start with a letter or a Chinese character and cannot start with http:// or https://. It can contain Chinese characters, English letters, digits, colons (:), underscores (_), periods (.), and hyphens (-).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>emrtest</p>
     */
    @NameInMap("ClusterName")
    public String clusterName;

    /**
     * <p>The cluster type. Valid values:</p>
     * <ul>
     * <li>DATALAKE: new data lake</li>
     * <li>OLAP: data analytics</li>
     * <li>DATAFLOW: real-time data streaming</li>
     * <li>DATASERVING: data serving</li>
     * <li>CUSTOM: custom colocation cluster</li>
     * <li>HADOOP: legacy data lake (deprecated, use the new data lake)</li>
     * </ul>
     * <p>If you create an EMR cluster for the first time after 17:00 on December 19, 2022 (UTC+8), you cannot select the HADOOP, DATA_SCIENCE, PRESTO, or ZOOKEEPER cluster type.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>DATALAKE</p>
     */
    @NameInMap("ClusterType")
    public String clusterType;

    /**
     * <p>Specifies whether to enable deletion protection for the cluster. Valid values:</p>
     * <ul>
     * <li>true: Enabled.</li>
     * <li>false: Disabled.</li>
     * </ul>
     * <p>Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DeletionProtection")
    public Boolean deletionProtection;

    /**
     * <p>The application deployment mode in the cluster. Valid values:</p>
     * <ul>
     * <li>NORMAL (default): Non-high-availability deployment. The cluster has one master node.</li>
     * <li>HA: High-availability deployment. High-availability deployment requires at least three master nodes.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>HA</p>
     */
    @NameInMap("DeployMode")
    public String deployMode;

    /**
     * <p>The cluster description.</p>
     * 
     * <strong>example:</strong>
     * <p>Emr cluster for ETL</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The node attributes. This parameter specifies the basic attributes of all ECS nodes in the cluster.</p>
     */
    @NameInMap("NodeAttributes")
    public String nodeAttributesShrink;

    /**
     * <p>The node group configuration array. The array element count N ranges from 1 to 100.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("NodeGroups")
    public String nodeGroupsShrink;

    /**
     * <p>The billing method. Valid values:</p>
     * <ul>
     * <li>PayAsYouGo: pay-as-you-go</li>
     * <li>Subscription: subscription</li>
     * </ul>
     * <p>Default value: PayAsYouGo.</p>
     * 
     * <strong>example:</strong>
     * <p>PayAsYouGo</p>
     */
    @NameInMap("PaymentType")
    public String paymentType;

    /**
     * <p>The list of coupons. The array element count N ranges from 1 to 100.</p>
     */
    @NameInMap("Promotions")
    public String promotionsShrink;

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
     * <p>The EMR release version. You can view the EMR release versions on the EMR cluster buy page.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>EMR-5.16.0</p>
     */
    @NameInMap("ReleaseVersion")
    public String releaseVersion;

    /**
     * <p>The resource group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmzabjyop****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The Kerberos security mode of the cluster. Valid values:</p>
     * <ul>
     * <li>NORMAL (default): Normal mode. Safe mode is not enabled.</li>
     * <li>KERBEROS: Safe mode. Safe mode is enabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>NORMAL</p>
     */
    @NameInMap("SecurityMode")
    public String securityMode;

    /**
     * <p>The subscription configuration. This parameter is required when PaymentType is set to Subscription.</p>
     */
    @NameInMap("SubscriptionConfig")
    public String subscriptionConfigShrink;

    /**
     * <p>The tags. Valid values of N: 0 to 20.</p>
     */
    @NameInMap("Tags")
    public String tagsShrink;

    public static RunClusterShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        RunClusterShrinkRequest self = new RunClusterShrinkRequest();
        return TeaModel.build(map, self);
    }

    public RunClusterShrinkRequest setApplicationConfigsShrink(String applicationConfigsShrink) {
        this.applicationConfigsShrink = applicationConfigsShrink;
        return this;
    }
    public String getApplicationConfigsShrink() {
        return this.applicationConfigsShrink;
    }

    public RunClusterShrinkRequest setApplicationsShrink(String applicationsShrink) {
        this.applicationsShrink = applicationsShrink;
        return this;
    }
    public String getApplicationsShrink() {
        return this.applicationsShrink;
    }

    public RunClusterShrinkRequest setBootstrapScriptsShrink(String bootstrapScriptsShrink) {
        this.bootstrapScriptsShrink = bootstrapScriptsShrink;
        return this;
    }
    public String getBootstrapScriptsShrink() {
        return this.bootstrapScriptsShrink;
    }

    public RunClusterShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public RunClusterShrinkRequest setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }
    public String getClusterName() {
        return this.clusterName;
    }

    public RunClusterShrinkRequest setClusterType(String clusterType) {
        this.clusterType = clusterType;
        return this;
    }
    public String getClusterType() {
        return this.clusterType;
    }

    public RunClusterShrinkRequest setDeletionProtection(Boolean deletionProtection) {
        this.deletionProtection = deletionProtection;
        return this;
    }
    public Boolean getDeletionProtection() {
        return this.deletionProtection;
    }

    public RunClusterShrinkRequest setDeployMode(String deployMode) {
        this.deployMode = deployMode;
        return this;
    }
    public String getDeployMode() {
        return this.deployMode;
    }

    public RunClusterShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public RunClusterShrinkRequest setNodeAttributesShrink(String nodeAttributesShrink) {
        this.nodeAttributesShrink = nodeAttributesShrink;
        return this;
    }
    public String getNodeAttributesShrink() {
        return this.nodeAttributesShrink;
    }

    public RunClusterShrinkRequest setNodeGroupsShrink(String nodeGroupsShrink) {
        this.nodeGroupsShrink = nodeGroupsShrink;
        return this;
    }
    public String getNodeGroupsShrink() {
        return this.nodeGroupsShrink;
    }

    public RunClusterShrinkRequest setPaymentType(String paymentType) {
        this.paymentType = paymentType;
        return this;
    }
    public String getPaymentType() {
        return this.paymentType;
    }

    public RunClusterShrinkRequest setPromotionsShrink(String promotionsShrink) {
        this.promotionsShrink = promotionsShrink;
        return this;
    }
    public String getPromotionsShrink() {
        return this.promotionsShrink;
    }

    public RunClusterShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public RunClusterShrinkRequest setReleaseVersion(String releaseVersion) {
        this.releaseVersion = releaseVersion;
        return this;
    }
    public String getReleaseVersion() {
        return this.releaseVersion;
    }

    public RunClusterShrinkRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public RunClusterShrinkRequest setSecurityMode(String securityMode) {
        this.securityMode = securityMode;
        return this;
    }
    public String getSecurityMode() {
        return this.securityMode;
    }

    public RunClusterShrinkRequest setSubscriptionConfigShrink(String subscriptionConfigShrink) {
        this.subscriptionConfigShrink = subscriptionConfigShrink;
        return this;
    }
    public String getSubscriptionConfigShrink() {
        return this.subscriptionConfigShrink;
    }

    public RunClusterShrinkRequest setTagsShrink(String tagsShrink) {
        this.tagsShrink = tagsShrink;
        return this;
    }
    public String getTagsShrink() {
        return this.tagsShrink;
    }

}
