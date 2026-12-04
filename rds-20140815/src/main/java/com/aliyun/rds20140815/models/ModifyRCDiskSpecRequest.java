// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class ModifyRCDiskSpecRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable automatic payment. Valid values:</p>
     * <ul>
     * <li><strong>true</strong> (default): Automatic payment is enabled. Make sure that your account balance is sufficient.</li>
     * <li><strong>false</strong>: Only an order is generated and no payment is made.</li>
     * </ul>
     * <blockquote>
     * <p>If the balance of your payment method is insufficient, you can set the AutoPay parameter to false to generate an unpaid order. Then, you can log on to the ApsaraDB RDS console to complete the payment.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("AutoPay")
    public Boolean autoPay;

    /**
     * <p>The new category of the cloud disk. Valid values:</p>
     * <ul>
     * <li><strong>cloud_essd</strong> (default): ESSD.</li>
     * <li><strong>cloud_auto</strong>: ESSD AutoPL cloud disk.</li>
     * <li><strong>cloud_ssd</strong>: standard SSD.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cloud_essd</p>
     */
    @NameInMap("DiskCategory")
    public String diskCategory;

    /**
     * <p>The ID of the cloud disk.</p>
     * 
     * <strong>example:</strong>
     * <p>rcd-wz9f3peueu5npsl****</p>
     */
    @NameInMap("DiskId")
    public String diskId;

    /**
     * <p>Specifies whether to perform a precheck before the specification change. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: A precheck is performed, but the specification change is not executed. The precheck checks items such as request parameters, request format, service limits, and inventory.</li>
     * <li><strong>false</strong> (default): A normal request is sent, and the specification change is executed immediately after the precheck succeeds.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The new performance level (PL) of the ESSD. Valid values:</p>
     * <ul>
     * <li><p><strong>PL1</strong> (default): A single disk delivers up to 50,000 random read/write IOPS.</p>
     * </li>
     * <li><p><strong>PL2</strong>: A single disk delivers up to 100,000 random read/write IOPS.</p>
     * </li>
     * <li><p><strong>PL3</strong>: A single disk delivers up to 1,000,000 random read/write IOPS.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PL2</p>
     */
    @NameInMap("PerformanceLevel")
    public String performanceLevel;

    /**
     * <p>The region ID of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static ModifyRCDiskSpecRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyRCDiskSpecRequest self = new ModifyRCDiskSpecRequest();
        return TeaModel.build(map, self);
    }

    public ModifyRCDiskSpecRequest setAutoPay(Boolean autoPay) {
        this.autoPay = autoPay;
        return this;
    }
    public Boolean getAutoPay() {
        return this.autoPay;
    }

    public ModifyRCDiskSpecRequest setDiskCategory(String diskCategory) {
        this.diskCategory = diskCategory;
        return this;
    }
    public String getDiskCategory() {
        return this.diskCategory;
    }

    public ModifyRCDiskSpecRequest setDiskId(String diskId) {
        this.diskId = diskId;
        return this;
    }
    public String getDiskId() {
        return this.diskId;
    }

    public ModifyRCDiskSpecRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public ModifyRCDiskSpecRequest setPerformanceLevel(String performanceLevel) {
        this.performanceLevel = performanceLevel;
        return this;
    }
    public String getPerformanceLevel() {
        return this.performanceLevel;
    }

    public ModifyRCDiskSpecRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
