// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class ModifyRCInstanceRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable automatic payment. Valid values:</p>
     * <ul>
     * <li><strong>true</strong> (default): enables automatic payment. Make sure that your account balance is sufficient.</li>
     * <li><strong>false</strong>: generates an order without deducting fees.<blockquote>
     * <p>If the balance of your payment method is insufficient, you can set the AutoPay parameter to false. An unpaid order is generated, and you can log on to the ApsaraDB RDS console to pay for the order.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("AutoPay")
    public Boolean autoPay;

    /**
     * <p>Specifies whether to automatically use coupons. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: yes. This is the default value.</li>
     * <li><strong>false</strong>: no.</li>
     * </ul>
     * <blockquote>
     * <p>If you use a coupon and then downgrade the instance type, the amount deducted by the voucher is not refunded.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("AutoUseCoupon")
    public Boolean autoUseCoupon;

    /**
     * <p>The extended business information. Pass the information as a JSON-formatted string.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;rds_ai_app&quot;:&quot;fvv_szgk&quot;}</p>
     */
    @NameInMap("BusinessInfo")
    public String businessInfo;

    /**
     * <p>The upgrade or downgrade direction of the instance. Valid values:</p>
     * <blockquote>
     * <p>You do not need to specify this parameter. The system automatically determines whether to upgrade or downgrade the instance. If you want to specify this parameter, follow these rules:</p>
     * </blockquote>
     * <ul>
     * <li><strong>Up</strong> (default): upgrades the instance type. Make sure that the balance of your payment method is sufficient.</li>
     * <li><strong>Down</strong>: downgrades the instance type. When the instance type specified by InstanceType is lower than the current instance type, set Direction to Down.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Up</p>
     */
    @NameInMap("Direction")
    public String direction;

    /**
     * <p>Specifies whether to perform a precheck on this operation. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: performs a precheck without modifying the instance. The system checks items such as request parameters, request format, service limits, and inventory.</li>
     * <li><strong>false</strong>: sends a normal request and modifies the instance directly after the request passes the precheck. This is the default value.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-uf62br2491p5l****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The destination instance type. For more information about the resource specifications supported by ApsaraDB RDS Target instances, see <a href="https://help.aliyun.com/document_detail/2844823.html">ApsaraDB RDS Target instance types</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>mysql.i8.large.2cm</p>
     */
    @NameInMap("InstanceType")
    public String instanceType;

    /**
     * <p>The coupon code.</p>
     * 
     * <strong>example:</strong>
     * <p>72329885****</p>
     */
    @NameInMap("PromotionCode")
    public String promotionCode;

    /**
     * <p>The restart time of the instance.</p>
     * <ul>
     * <li>If RebootWhenFinished is set to <strong>false</strong> and the instance is in the <strong>Running</strong> state, you <strong>must</strong> specify a restart time within 48 hours.</li>
     * <li>Specify the time in the ISO 8601 standard in the <code>yyyy-MM-ddTHH:mmZ</code> format. The time must be in UTC.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2025-04-03T12:05Z</p>
     */
    @NameInMap("RebootTime")
    public String rebootTime;

    /**
     * <p>Specifies whether to immediately restart the instance after the instance type change is complete. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: yes. This is the default value.</li>
     * <li><strong>false</strong>: no.</li>
     * </ul>
     * <blockquote>
     * <p>If the instance is in the <strong>Stopped</strong> state, it remains in the original state and is not restarted even if you set RebootWhenFinished=true.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("RebootWhenFinished")
    public Boolean rebootWhenFinished;

    /**
     * <p>The region ID of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hagnzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static ModifyRCInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyRCInstanceRequest self = new ModifyRCInstanceRequest();
        return TeaModel.build(map, self);
    }

    public ModifyRCInstanceRequest setAutoPay(Boolean autoPay) {
        this.autoPay = autoPay;
        return this;
    }
    public Boolean getAutoPay() {
        return this.autoPay;
    }

    public ModifyRCInstanceRequest setAutoUseCoupon(Boolean autoUseCoupon) {
        this.autoUseCoupon = autoUseCoupon;
        return this;
    }
    public Boolean getAutoUseCoupon() {
        return this.autoUseCoupon;
    }

    public ModifyRCInstanceRequest setBusinessInfo(String businessInfo) {
        this.businessInfo = businessInfo;
        return this;
    }
    public String getBusinessInfo() {
        return this.businessInfo;
    }

    public ModifyRCInstanceRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public ModifyRCInstanceRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public ModifyRCInstanceRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ModifyRCInstanceRequest setInstanceType(String instanceType) {
        this.instanceType = instanceType;
        return this;
    }
    public String getInstanceType() {
        return this.instanceType;
    }

    public ModifyRCInstanceRequest setPromotionCode(String promotionCode) {
        this.promotionCode = promotionCode;
        return this;
    }
    public String getPromotionCode() {
        return this.promotionCode;
    }

    public ModifyRCInstanceRequest setRebootTime(String rebootTime) {
        this.rebootTime = rebootTime;
        return this;
    }
    public String getRebootTime() {
        return this.rebootTime;
    }

    public ModifyRCInstanceRequest setRebootWhenFinished(Boolean rebootWhenFinished) {
        this.rebootWhenFinished = rebootWhenFinished;
        return this;
    }
    public Boolean getRebootWhenFinished() {
        return this.rebootWhenFinished;
    }

    public ModifyRCInstanceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
