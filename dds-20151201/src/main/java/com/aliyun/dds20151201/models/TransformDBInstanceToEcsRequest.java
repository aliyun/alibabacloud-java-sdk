// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dds20151201.models;

import com.aliyun.tea.*;

public class TransformDBInstanceToEcsRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable automatic payment for the order. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Enables automatic payment for the order.</li>
     * <li><strong>false</strong>: Requires manual payment for the order.</li>
     * </ul>
     * <blockquote>
     * <p>Default value: <strong>true</strong>.</p>
     * </blockquote>
     * <blockquote>
     * <p>The migration order for a pay-as-you-go instance is a zero-amount order and automatic payment is always applied. This parameter does not take effect.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("AutoPay")
    public Boolean autoPay;

    /**
     * <p>Specifies whether to use a coupon. Valid values:</p>
     * <ul>
     * <li><strong>default</strong>: The default coupon.</li>
     * <li><strong>youhuiquan_promotion_option_id_for_blank</strong>: No coupon is used.</li>
     * <li>Other values: A custom coupon.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>youhuiquan_promotion_option_id_for_blank</p>
     */
    @NameInMap("CouponNo")
    public String couponNo;

    /**
     * <p>The ID of the local disk instance to be migrated.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dds-2zeb2d64cb46xxxx</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The target cloud disk storage type after migration. Valid values: <strong>cloud_essd1</strong> and <strong>cloud_auto</strong>.</p>
     * <blockquote>
     * <p>If this parameter is not specified, the system automatically selects a value. If instance storage capacity of the original instance is less than 40 GB, the default value is <strong>cloud_essd1</strong>. Otherwise, the default value is <strong>cloud_auto</strong>. If <strong>cloud_auto</strong> is selected, instance storage capacity must be at least 40 GB.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cloud_auto</p>
     */
    @NameInMap("DBInstanceStorageType")
    public String DBInstanceStorageType;

    /**
     * <p>The effective period of the configuration change. Valid values:</p>
     * <ul>
     * <li><strong>Immediately</strong>: Default value. Takes effect immediately.</li>
     * <li><strong>MaintainTime</strong>: Takes effect during the maintenance window of the instance.</li>
     * <li><strong>TimePoint</strong>: Takes effect at a specified point in time.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Immediately</p>
     */
    @NameInMap("EffectiveTime")
    public String effectiveTime;

    /**
     * <p>The type of the configuration change. Valid values:</p>
     * <ul>
     * <li><strong>UPGRADE</strong>: Upgrades the configuration.</li>
     * <li><strong>DOWNGRADE</strong>: Downgrades the configuration.</li>
     * </ul>
     * <blockquote>
     * <p>Only pay-as-you-go instances are supported.</p>
     * </blockquote>
     * <blockquote>
     * <p>Default value: <strong>UPGRADE</strong>. Cross-architecture migration is processed as an upgrade. Set this parameter to UPGRADE.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>UPGRADE</p>
     */
    @NameInMap("OrderType")
    public String orderType;

    /**
     * <p>Instance storage capacity of the replica set. Unit: GB.</p>
     * <blockquote>
     * <p>If this parameter is not specified, instance storage capacity of the original instance remains unchanged. The specified value cannot be less than instance storage capacity of the original instance because downgrades are not supported. If the target storage type is <strong>cloud_auto</strong>, instance storage capacity must be at least 40 GB.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("Storage")
    public Integer storage;

    /**
     * <p>The target instance type for the cloud disk instance after migration. This parameter is required. The value must be a replica set instance type supported by the cloud disk architecture.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>mdb.shard.2x.2xlarge.d</p>
     */
    @NameInMap("TargetClass")
    public String targetClass;

    public static TransformDBInstanceToEcsRequest build(java.util.Map<String, ?> map) throws Exception {
        TransformDBInstanceToEcsRequest self = new TransformDBInstanceToEcsRequest();
        return TeaModel.build(map, self);
    }

    public TransformDBInstanceToEcsRequest setAutoPay(Boolean autoPay) {
        this.autoPay = autoPay;
        return this;
    }
    public Boolean getAutoPay() {
        return this.autoPay;
    }

    public TransformDBInstanceToEcsRequest setCouponNo(String couponNo) {
        this.couponNo = couponNo;
        return this;
    }
    public String getCouponNo() {
        return this.couponNo;
    }

    public TransformDBInstanceToEcsRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public TransformDBInstanceToEcsRequest setDBInstanceStorageType(String DBInstanceStorageType) {
        this.DBInstanceStorageType = DBInstanceStorageType;
        return this;
    }
    public String getDBInstanceStorageType() {
        return this.DBInstanceStorageType;
    }

    public TransformDBInstanceToEcsRequest setEffectiveTime(String effectiveTime) {
        this.effectiveTime = effectiveTime;
        return this;
    }
    public String getEffectiveTime() {
        return this.effectiveTime;
    }

    public TransformDBInstanceToEcsRequest setOrderType(String orderType) {
        this.orderType = orderType;
        return this;
    }
    public String getOrderType() {
        return this.orderType;
    }

    public TransformDBInstanceToEcsRequest setStorage(Integer storage) {
        this.storage = storage;
        return this;
    }
    public Integer getStorage() {
        return this.storage;
    }

    public TransformDBInstanceToEcsRequest setTargetClass(String targetClass) {
        this.targetClass = targetClass;
        return this;
    }
    public String getTargetClass() {
        return this.targetClass;
    }

}
