// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class GetDiskPoolResponseBody extends TeaModel {
    /**
     * <p>The disk pool instances.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("DiskPool")
    public GetDiskPoolResponseBodyDiskPool diskPool;

    /**
     * <p>The request ID. This ID is returned regardless of whether the API call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>C123F94F-4E38-19AE-942A-A8D6F44F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetDiskPoolResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDiskPoolResponseBody self = new GetDiskPoolResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDiskPoolResponseBody setDiskPool(GetDiskPoolResponseBodyDiskPool diskPool) {
        this.diskPool = diskPool;
        return this;
    }
    public GetDiskPoolResponseBodyDiskPool getDiskPool() {
        return this.diskPool;
    }

    public GetDiskPoolResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetDiskPoolResponseBodyDiskPoolTag extends TeaModel {
        /**
         * <p>The tag key of the dedicated cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>ack.aliyun.com</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value of the dedicated cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>jslcht</p>
         */
        @NameInMap("Value")
        public String value;

        public static GetDiskPoolResponseBodyDiskPoolTag build(java.util.Map<String, ?> map) throws Exception {
            GetDiskPoolResponseBodyDiskPoolTag self = new GetDiskPoolResponseBodyDiskPoolTag();
            return TeaModel.build(map, self);
        }

        public GetDiskPoolResponseBodyDiskPoolTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public GetDiskPoolResponseBodyDiskPoolTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class GetDiskPoolResponseBodyDiskPool extends TeaModel {
        /**
         * <p>The user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1587697898****</p>
         */
        @NameInMap("AliUid")
        public String aliUid;

        /**
         * <p>The automatic expansion policy.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;enableAutoExpand&quot;:true,&quot;enableAutoShrink&quot;:false,&quot;expandTargetThreshold&quot;:0.1,&quot;expandTriggerFreeThreshold&quot;:0.2}</p>
         */
        @NameInMap("AutoResizePolicy")
        public String autoResizePolicy;

        /**
         * <p>The performance density, which is the throughput delivered per GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>0.1</p>
         */
        @NameInMap("BpsPerGb")
        public Double bpsPerGb;

        /**
         * <p>The capacity of the disk pool in GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>10240</p>
         */
        @NameInMap("CapacityGb")
        public Long capacityGb;

        /**
         * <p>The creation timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1797584227</p>
         */
        @NameInMap("CreateAt")
        public Long createAt;

        /**
         * <p>The release timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1797584227</p>
         */
        @NameInMap("DeleteAt")
        public Long deleteAt;

        /**
         * <p>The number of created cloud disks.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("DeviceCreatedCount")
        public Long deviceCreatedCount;

        /**
         * <p>The total capacity of the created cloud disks.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("DeviceCreatedSizeGb")
        public Long deviceCreatedSizeGb;

        /**
         * <p>The cloud disk category. Valid values:</p>
         * <ul>
         * <li>cloud_agentic_disk: Agentic Disk.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cloud_agentic_disk</p>
         */
        @NameInMap("DiskCategory")
        public String diskCategory;

        /**
         * <p>The ID of the disk pool instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dp-xxxxx</p>
         */
        @NameInMap("DiskPoolId")
        public String diskPoolId;

        /**
         * <p>The name of the disk pool.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("DiskPoolName")
        public String diskPoolName;

        /**
         * <p>Specifies whether automatic capacity expansion is enabled. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableAutoExpand")
        public Boolean enableAutoExpand;

        /**
         * <p>Specifies whether automatic scale-in is enabled for the cluster. Default value: false. This parameter cannot be modified.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("EnableAutoShrink")
        public Boolean enableAutoShrink;

        /**
         * <p>The automatic expansion capacity is calculated by multiplying the total capacity of the disk pool by the expansion step. Valid values for the expansion step range from 0.1 to 1, which corresponds to 10% to 100%. Default value: 0.1. This field is currently returned in the AutoResizePolicy field and is not returned separately.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("ExpandTargetThreshold")
        public Double expandTargetThreshold;

        /**
         * <p>The percentage of remaining capacity in the disk pool that triggers expansion. Automatic expansion is triggered when the percentage of remaining capacity in the disk pool is less than or equal to this threshold. Valid values range from 0.1 to 0.5, which corresponds to 10% to 50%. Default value: 0.4. This field is currently returned in the AutoResizePolicy field and is not returned separately.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("ExpandTriggerFreeThreshold")
        public Double expandTriggerFreeThreshold;

        /**
         * <p>The timestamp of the last expansion.</p>
         * 
         * <strong>example:</strong>
         * <p>1797584227</p>
         */
        @NameInMap("LastResizeAt")
        public Long lastResizeAt;

        /**
         * <p>The modification timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1797584227</p>
         */
        @NameInMap("ModifyAt")
        public Long modifyAt;

        /**
         * <p>The billing method. Only pay-as-you-go is currently supported. Default value: POSTPAY. This field is currently not returned.</p>
         * 
         * <strong>example:</strong>
         * <p>POSTPAY</p>
         */
        @NameInMap("PaymentType")
        public String paymentType;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The ID of the enterprise resource group to which the disk pool belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-aek3lwgiiepiijq</p>
         */
        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The status of the disk pool.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The list of tags, which contains up to 20 sub-items.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("Tag")
        public java.util.List<GetDiskPoolResponseBodyDiskPoolTag> tag;

        /**
         * <p>The disk pool type. Valid values:</p>
         * <ul>
         * <li>Standard: Basic.
         * Default value: Standard.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Standard</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The timestamp of the type change.</p>
         * 
         * <strong>example:</strong>
         * <p>1797584227</p>
         */
        @NameInMap("TypeChangedAt")
        public Long typeChangedAt;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-k</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static GetDiskPoolResponseBodyDiskPool build(java.util.Map<String, ?> map) throws Exception {
            GetDiskPoolResponseBodyDiskPool self = new GetDiskPoolResponseBodyDiskPool();
            return TeaModel.build(map, self);
        }

        public GetDiskPoolResponseBodyDiskPool setAliUid(String aliUid) {
            this.aliUid = aliUid;
            return this;
        }
        public String getAliUid() {
            return this.aliUid;
        }

        public GetDiskPoolResponseBodyDiskPool setAutoResizePolicy(String autoResizePolicy) {
            this.autoResizePolicy = autoResizePolicy;
            return this;
        }
        public String getAutoResizePolicy() {
            return this.autoResizePolicy;
        }

        public GetDiskPoolResponseBodyDiskPool setBpsPerGb(Double bpsPerGb) {
            this.bpsPerGb = bpsPerGb;
            return this;
        }
        public Double getBpsPerGb() {
            return this.bpsPerGb;
        }

        public GetDiskPoolResponseBodyDiskPool setCapacityGb(Long capacityGb) {
            this.capacityGb = capacityGb;
            return this;
        }
        public Long getCapacityGb() {
            return this.capacityGb;
        }

        public GetDiskPoolResponseBodyDiskPool setCreateAt(Long createAt) {
            this.createAt = createAt;
            return this;
        }
        public Long getCreateAt() {
            return this.createAt;
        }

        public GetDiskPoolResponseBodyDiskPool setDeleteAt(Long deleteAt) {
            this.deleteAt = deleteAt;
            return this;
        }
        public Long getDeleteAt() {
            return this.deleteAt;
        }

        public GetDiskPoolResponseBodyDiskPool setDeviceCreatedCount(Long deviceCreatedCount) {
            this.deviceCreatedCount = deviceCreatedCount;
            return this;
        }
        public Long getDeviceCreatedCount() {
            return this.deviceCreatedCount;
        }

        public GetDiskPoolResponseBodyDiskPool setDeviceCreatedSizeGb(Long deviceCreatedSizeGb) {
            this.deviceCreatedSizeGb = deviceCreatedSizeGb;
            return this;
        }
        public Long getDeviceCreatedSizeGb() {
            return this.deviceCreatedSizeGb;
        }

        public GetDiskPoolResponseBodyDiskPool setDiskCategory(String diskCategory) {
            this.diskCategory = diskCategory;
            return this;
        }
        public String getDiskCategory() {
            return this.diskCategory;
        }

        public GetDiskPoolResponseBodyDiskPool setDiskPoolId(String diskPoolId) {
            this.diskPoolId = diskPoolId;
            return this;
        }
        public String getDiskPoolId() {
            return this.diskPoolId;
        }

        public GetDiskPoolResponseBodyDiskPool setDiskPoolName(String diskPoolName) {
            this.diskPoolName = diskPoolName;
            return this;
        }
        public String getDiskPoolName() {
            return this.diskPoolName;
        }

        public GetDiskPoolResponseBodyDiskPool setEnableAutoExpand(Boolean enableAutoExpand) {
            this.enableAutoExpand = enableAutoExpand;
            return this;
        }
        public Boolean getEnableAutoExpand() {
            return this.enableAutoExpand;
        }

        public GetDiskPoolResponseBodyDiskPool setEnableAutoShrink(Boolean enableAutoShrink) {
            this.enableAutoShrink = enableAutoShrink;
            return this;
        }
        public Boolean getEnableAutoShrink() {
            return this.enableAutoShrink;
        }

        public GetDiskPoolResponseBodyDiskPool setExpandTargetThreshold(Double expandTargetThreshold) {
            this.expandTargetThreshold = expandTargetThreshold;
            return this;
        }
        public Double getExpandTargetThreshold() {
            return this.expandTargetThreshold;
        }

        public GetDiskPoolResponseBodyDiskPool setExpandTriggerFreeThreshold(Double expandTriggerFreeThreshold) {
            this.expandTriggerFreeThreshold = expandTriggerFreeThreshold;
            return this;
        }
        public Double getExpandTriggerFreeThreshold() {
            return this.expandTriggerFreeThreshold;
        }

        public GetDiskPoolResponseBodyDiskPool setLastResizeAt(Long lastResizeAt) {
            this.lastResizeAt = lastResizeAt;
            return this;
        }
        public Long getLastResizeAt() {
            return this.lastResizeAt;
        }

        public GetDiskPoolResponseBodyDiskPool setModifyAt(Long modifyAt) {
            this.modifyAt = modifyAt;
            return this;
        }
        public Long getModifyAt() {
            return this.modifyAt;
        }

        public GetDiskPoolResponseBodyDiskPool setPaymentType(String paymentType) {
            this.paymentType = paymentType;
            return this;
        }
        public String getPaymentType() {
            return this.paymentType;
        }

        public GetDiskPoolResponseBodyDiskPool setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetDiskPoolResponseBodyDiskPool setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public GetDiskPoolResponseBodyDiskPool setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetDiskPoolResponseBodyDiskPool setTag(java.util.List<GetDiskPoolResponseBodyDiskPoolTag> tag) {
            this.tag = tag;
            return this;
        }
        public java.util.List<GetDiskPoolResponseBodyDiskPoolTag> getTag() {
            return this.tag;
        }

        public GetDiskPoolResponseBodyDiskPool setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetDiskPoolResponseBodyDiskPool setTypeChangedAt(Long typeChangedAt) {
            this.typeChangedAt = typeChangedAt;
            return this;
        }
        public Long getTypeChangedAt() {
            return this.typeChangedAt;
        }

        public GetDiskPoolResponseBodyDiskPool setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

}
