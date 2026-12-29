// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class CreateDiskPoolRequest extends TeaModel {
    /**
     * <p>The capacity of the disk pool in GiB.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10240</p>
     */
    @NameInMap("CapacityGb")
    public Long capacityGb;

    /**
     * <p>The client token that is used to identify the request.</p>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-12d3-a456-42665544****</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The name of the disk pool.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("DiskPoolName")
    public String diskPoolName;

    /**
     * <p>Specifies whether to enable automatic capacity expansion. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("EnableAutoExpand")
    public Boolean enableAutoExpand;

    /**
     * <p>The expansion step used to calculate the automatically expanded capacity. The expanded capacity equals the total capacity of the disk pool multiplied by the expansion step. Valid values: 0.1 to 1, which corresponds to 10% to 100%. Default value: 0.1.</p>
     * 
     * <strong>example:</strong>
     * <p>0.1</p>
     */
    @NameInMap("ExpandTargetThreshold")
    public Double expandTargetThreshold;

    /**
     * <p>The percentage of remaining capacity in the disk pool that triggers capacity expansion. When the percentage of remaining capacity in the disk pool is less than or equal to the trigger threshold, automatic capacity expansion is triggered. Valid values: 0.1 to 0.5, which corresponds to 10% to 50%. Default value: 0.4.</p>
     * 
     * <strong>example:</strong>
     * <p>0.2</p>
     */
    @NameInMap("ExpandTriggerFreeThreshold")
    public Double expandTriggerFreeThreshold;

    /**
     * <p>The billing method. Only pay-as-you-go is supported. Default value: POSTPAY.</p>
     * 
     * <strong>example:</strong>
     * <p>POSTPAY</p>
     */
    @NameInMap("PaymentType")
    public String paymentType;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the resource group. This parameter is not supported.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-aekz*****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The tag key-value pairs of the resource. This parameter is not supported.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("Tag")
    public java.util.List<CreateDiskPoolRequestTag> tag;

    /**
     * <p>The type of the disk pool. Valid values:</p>
     * <ul>
     * <li>Standard: Basic.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Standard</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>The zone ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai-f</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static CreateDiskPoolRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDiskPoolRequest self = new CreateDiskPoolRequest();
        return TeaModel.build(map, self);
    }

    public CreateDiskPoolRequest setCapacityGb(Long capacityGb) {
        this.capacityGb = capacityGb;
        return this;
    }
    public Long getCapacityGb() {
        return this.capacityGb;
    }

    public CreateDiskPoolRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateDiskPoolRequest setDiskPoolName(String diskPoolName) {
        this.diskPoolName = diskPoolName;
        return this;
    }
    public String getDiskPoolName() {
        return this.diskPoolName;
    }

    public CreateDiskPoolRequest setEnableAutoExpand(Boolean enableAutoExpand) {
        this.enableAutoExpand = enableAutoExpand;
        return this;
    }
    public Boolean getEnableAutoExpand() {
        return this.enableAutoExpand;
    }

    public CreateDiskPoolRequest setExpandTargetThreshold(Double expandTargetThreshold) {
        this.expandTargetThreshold = expandTargetThreshold;
        return this;
    }
    public Double getExpandTargetThreshold() {
        return this.expandTargetThreshold;
    }

    public CreateDiskPoolRequest setExpandTriggerFreeThreshold(Double expandTriggerFreeThreshold) {
        this.expandTriggerFreeThreshold = expandTriggerFreeThreshold;
        return this;
    }
    public Double getExpandTriggerFreeThreshold() {
        return this.expandTriggerFreeThreshold;
    }

    public CreateDiskPoolRequest setPaymentType(String paymentType) {
        this.paymentType = paymentType;
        return this;
    }
    public String getPaymentType() {
        return this.paymentType;
    }

    public CreateDiskPoolRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateDiskPoolRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateDiskPoolRequest setTag(java.util.List<CreateDiskPoolRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<CreateDiskPoolRequestTag> getTag() {
        return this.tag;
    }

    public CreateDiskPoolRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public CreateDiskPoolRequest setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

    public static class CreateDiskPoolRequestTag extends TeaModel {
        /**
         * <p>The tag key of the resource. Valid values of N: 1 to 20. The tag key cannot be an empty string. It can be up to 128 characters in length and cannot start with aliyun or acs:. It cannot contain http:// or https://.</p>
         * 
         * <strong>example:</strong>
         * <p>tag-key</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value of the resource. Valid values of N: 1 to 20. The tag value can be an empty string. It can be up to 128 characters in length and cannot start with acs:. It cannot contain http:// or https://.</p>
         * 
         * <strong>example:</strong>
         * <p>tag-value</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateDiskPoolRequestTag build(java.util.Map<String, ?> map) throws Exception {
            CreateDiskPoolRequestTag self = new CreateDiskPoolRequestTag();
            return TeaModel.build(map, self);
        }

        public CreateDiskPoolRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateDiskPoolRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
