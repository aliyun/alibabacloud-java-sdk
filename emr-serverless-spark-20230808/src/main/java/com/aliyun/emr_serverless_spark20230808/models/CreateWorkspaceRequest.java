// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr_serverless_spark20230808.models;

import com.aliyun.tea.*;

public class CreateWorkspaceRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable auto-renewal. This parameter is required when the paymentType parameter is set to Pre.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("autoRenew")
    public String autoRenew;

    /**
     * <p>The auto-renewal period. This parameter is required when the paymentType parameter is set to Pre.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("autoRenewPeriod")
    public String autoRenewPeriod;

    /**
     * <p>The auto-renewal epoch. This parameter is required when the paymentType parameter is set to Pre.</p>
     * 
     * <strong>example:</strong>
     * <p>month</p>
     */
    @NameInMap("autoRenewPeriodUnit")
    public String autoRenewPeriodUnit;

    /**
     * <p>Specifies whether to automatically start a session.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("autoStartSessionCluster")
    public Boolean autoStartSessionCluster;

    /**
     * <p>The client token that is used to ensure idempotence.</p>
     * 
     * <strong>example:</strong>
     * <p>8e6aae2810c8f67229ca70bb31cd****</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    /**
     * <p>The DLF catalog information.</p>
     * 
     * <strong>example:</strong>
     * <p>123xxxxx</p>
     */
    @NameInMap("dlfCatalogId")
    public String dlfCatalogId;

    /**
     * <p>The DLF binding type.</p>
     * 
     * <strong>example:</strong>
     * <p>dlf1.0</p>
     */
    @NameInMap("dlfType")
    public String dlfType;

    /**
     * <p>The number of subscription periods. This parameter is required when the paymentType parameter is set to Pre.</p>
     * 
     * <strong>example:</strong>
     * <p>12452</p>
     */
    @NameInMap("duration")
    public String duration;

    /**
     * <p>The list of GPU instance types.</p>
     */
    @NameInMap("gpuSpec")
    public java.util.List<String> gpuSpec;

    /**
     * <p>The OSS bucket.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://test-bucket/</p>
     */
    @NameInMap("ossBucket")
    public String ossBucket;

    /**
     * <p>The subscription period.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("paymentDurationUnit")
    public String paymentDurationUnit;

    /**
     * <p>The billing method of the instance. Valid values:</p>
     * <ul>
     * <li>PayAsYouGo: pay-as-you-go.</li>
     * <li>Pre: subscription.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PayAsYouGo</p>
     */
    @NameInMap("paymentType")
    public String paymentType;

    /**
     * <p>This parameter is supported only when you create a subscription instance. Use the voucher option ID returned by the price inquiry API. To not use a voucher, set this parameter to youhuiquan_promotion_option_id_for_blank. If this parameter is omitted, the previous call behavior is maintained.</p>
     * 
     * <strong>example:</strong>
     * <p>youhuiquan_promotion_option_id_for_blank</p>
     */
    @NameInMap("promotionOptionNo")
    public String promotionOptionNo;

    /**
     * <p>The name of the RAM role used to execute Spark jobs.</p>
     * 
     * <strong>example:</strong>
     * <p>AliyunEMRSparkJobRunDefaultRole</p>
     */
    @NameInMap("ramRoleName")
    public String ramRoleName;

    /**
     * <p>The release type.</p>
     * 
     * <strong>example:</strong>
     * <p>pro</p>
     */
    @NameInMap("releaseType")
    public String releaseType;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmwpi66knkxny</p>
     */
    @NameInMap("resourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The resource specifications.</p>
     */
    @NameInMap("resourceSpec")
    public CreateWorkspaceRequestResourceSpec resourceSpec;

    /**
     * <p>The list of tags.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>false</p>
     */
    @NameInMap("tag")
    public java.util.List<CreateWorkspaceRequestTag> tag;

    /**
     * <p>The name of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("workspaceName")
    public String workspaceName;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    public static CreateWorkspaceRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateWorkspaceRequest self = new CreateWorkspaceRequest();
        return TeaModel.build(map, self);
    }

    public CreateWorkspaceRequest setAutoRenew(String autoRenew) {
        this.autoRenew = autoRenew;
        return this;
    }
    public String getAutoRenew() {
        return this.autoRenew;
    }

    public CreateWorkspaceRequest setAutoRenewPeriod(String autoRenewPeriod) {
        this.autoRenewPeriod = autoRenewPeriod;
        return this;
    }
    public String getAutoRenewPeriod() {
        return this.autoRenewPeriod;
    }

    public CreateWorkspaceRequest setAutoRenewPeriodUnit(String autoRenewPeriodUnit) {
        this.autoRenewPeriodUnit = autoRenewPeriodUnit;
        return this;
    }
    public String getAutoRenewPeriodUnit() {
        return this.autoRenewPeriodUnit;
    }

    public CreateWorkspaceRequest setAutoStartSessionCluster(Boolean autoStartSessionCluster) {
        this.autoStartSessionCluster = autoStartSessionCluster;
        return this;
    }
    public Boolean getAutoStartSessionCluster() {
        return this.autoStartSessionCluster;
    }

    public CreateWorkspaceRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateWorkspaceRequest setDlfCatalogId(String dlfCatalogId) {
        this.dlfCatalogId = dlfCatalogId;
        return this;
    }
    public String getDlfCatalogId() {
        return this.dlfCatalogId;
    }

    public CreateWorkspaceRequest setDlfType(String dlfType) {
        this.dlfType = dlfType;
        return this;
    }
    public String getDlfType() {
        return this.dlfType;
    }

    public CreateWorkspaceRequest setDuration(String duration) {
        this.duration = duration;
        return this;
    }
    public String getDuration() {
        return this.duration;
    }

    public CreateWorkspaceRequest setGpuSpec(java.util.List<String> gpuSpec) {
        this.gpuSpec = gpuSpec;
        return this;
    }
    public java.util.List<String> getGpuSpec() {
        return this.gpuSpec;
    }

    public CreateWorkspaceRequest setOssBucket(String ossBucket) {
        this.ossBucket = ossBucket;
        return this;
    }
    public String getOssBucket() {
        return this.ossBucket;
    }

    public CreateWorkspaceRequest setPaymentDurationUnit(String paymentDurationUnit) {
        this.paymentDurationUnit = paymentDurationUnit;
        return this;
    }
    public String getPaymentDurationUnit() {
        return this.paymentDurationUnit;
    }

    public CreateWorkspaceRequest setPaymentType(String paymentType) {
        this.paymentType = paymentType;
        return this;
    }
    public String getPaymentType() {
        return this.paymentType;
    }

    public CreateWorkspaceRequest setPromotionOptionNo(String promotionOptionNo) {
        this.promotionOptionNo = promotionOptionNo;
        return this;
    }
    public String getPromotionOptionNo() {
        return this.promotionOptionNo;
    }

    public CreateWorkspaceRequest setRamRoleName(String ramRoleName) {
        this.ramRoleName = ramRoleName;
        return this;
    }
    public String getRamRoleName() {
        return this.ramRoleName;
    }

    public CreateWorkspaceRequest setReleaseType(String releaseType) {
        this.releaseType = releaseType;
        return this;
    }
    public String getReleaseType() {
        return this.releaseType;
    }

    public CreateWorkspaceRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateWorkspaceRequest setResourceSpec(CreateWorkspaceRequestResourceSpec resourceSpec) {
        this.resourceSpec = resourceSpec;
        return this;
    }
    public CreateWorkspaceRequestResourceSpec getResourceSpec() {
        return this.resourceSpec;
    }

    public CreateWorkspaceRequest setTag(java.util.List<CreateWorkspaceRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<CreateWorkspaceRequestTag> getTag() {
        return this.tag;
    }

    public CreateWorkspaceRequest setWorkspaceName(String workspaceName) {
        this.workspaceName = workspaceName;
        return this;
    }
    public String getWorkspaceName() {
        return this.workspaceName;
    }

    public CreateWorkspaceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public static class CreateWorkspaceRequestResourceSpec extends TeaModel {
        /**
         * <p>The resource limit of the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("cu")
        public String cu;

        /**
         * <p>The number of GPUs.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("gpu")
        public Integer gpu;

        public static CreateWorkspaceRequestResourceSpec build(java.util.Map<String, ?> map) throws Exception {
            CreateWorkspaceRequestResourceSpec self = new CreateWorkspaceRequestResourceSpec();
            return TeaModel.build(map, self);
        }

        public CreateWorkspaceRequestResourceSpec setCu(String cu) {
            this.cu = cu;
            return this;
        }
        public String getCu() {
            return this.cu;
        }

        public CreateWorkspaceRequestResourceSpec setGpu(Integer gpu) {
            this.gpu = gpu;
            return this;
        }
        public Integer getGpu() {
            return this.gpu;
        }

    }

    public static class CreateWorkspaceRequestTag extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>key</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>value</p>
         */
        @NameInMap("value")
        public String value;

        public static CreateWorkspaceRequestTag build(java.util.Map<String, ?> map) throws Exception {
            CreateWorkspaceRequestTag self = new CreateWorkspaceRequestTag();
            return TeaModel.build(map, self);
        }

        public CreateWorkspaceRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateWorkspaceRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
