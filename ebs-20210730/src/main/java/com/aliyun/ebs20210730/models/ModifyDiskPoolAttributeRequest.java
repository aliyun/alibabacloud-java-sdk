// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class ModifyDiskPoolAttributeRequest extends TeaModel {
    /**
     * <p>The client token that uniquely identifies the request.</p>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-12d3-a456-42665544****</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The ID of the disk pool.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dp-xxxx</p>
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
     * <p>Specifies whether to enable automatic capacity expansion.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("EnableAutoExpand")
    public Boolean enableAutoExpand;

    /**
     * <p>The expansion step for automatic capacity expansion. The expanded capacity equals the total capacity of the disk pool multiplied by the expansion step. Valid values: 0.1 to 1, which indicates 10% to 100%.</p>
     * 
     * <strong>example:</strong>
     * <p>0.1</p>
     */
    @NameInMap("ExpandTargetThreshold")
    public Double expandTargetThreshold;

    /**
     * <p>The percentage of remaining capacity in the disk pool that triggers automatic expansion. When the remaining capacity percentage is less than or equal to this threshold, automatic expansion is triggered. Valid values: 0.1 to 0.5, which indicates 10% to 50%.</p>
     * 
     * <strong>example:</strong>
     * <p>0.2</p>
     */
    @NameInMap("ExpandTriggerFreeThreshold")
    public Double expandTriggerFreeThreshold;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static ModifyDiskPoolAttributeRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyDiskPoolAttributeRequest self = new ModifyDiskPoolAttributeRequest();
        return TeaModel.build(map, self);
    }

    public ModifyDiskPoolAttributeRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public ModifyDiskPoolAttributeRequest setDiskPoolId(String diskPoolId) {
        this.diskPoolId = diskPoolId;
        return this;
    }
    public String getDiskPoolId() {
        return this.diskPoolId;
    }

    public ModifyDiskPoolAttributeRequest setDiskPoolName(String diskPoolName) {
        this.diskPoolName = diskPoolName;
        return this;
    }
    public String getDiskPoolName() {
        return this.diskPoolName;
    }

    public ModifyDiskPoolAttributeRequest setEnableAutoExpand(Boolean enableAutoExpand) {
        this.enableAutoExpand = enableAutoExpand;
        return this;
    }
    public Boolean getEnableAutoExpand() {
        return this.enableAutoExpand;
    }

    public ModifyDiskPoolAttributeRequest setExpandTargetThreshold(Double expandTargetThreshold) {
        this.expandTargetThreshold = expandTargetThreshold;
        return this;
    }
    public Double getExpandTargetThreshold() {
        return this.expandTargetThreshold;
    }

    public ModifyDiskPoolAttributeRequest setExpandTriggerFreeThreshold(Double expandTriggerFreeThreshold) {
        this.expandTriggerFreeThreshold = expandTriggerFreeThreshold;
        return this;
    }
    public Double getExpandTriggerFreeThreshold() {
        return this.expandTriggerFreeThreshold;
    }

    public ModifyDiskPoolAttributeRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
