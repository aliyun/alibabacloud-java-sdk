// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20171214.models;

import com.aliyun.tea.*;

public class SetResellerUserStatusRequest extends TeaModel {
    /**
     * <p>The business type. Valid values:</p>
     * <ul>
     * <li>FREEZE: User freeze.</li>
     * <li>TRUSTEESHIP: User trusteeship.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>FREEZE</p>
     */
    @NameInMap("BusinessType")
    public String businessType;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("OwnerId")
    public String ownerId;

    /**
     * <p>The user status to set. Valid values:</p>
     * <ul>
     * <li>Freeze: The frozen status.</li>
     * <li>Thaw: The unfrozen status.</li>
     * <li>Trusteeship: The trusteeship status.</li>
     * <li>TrusteeshipCancel: The non-trusteeship status.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Freeze</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The shutdown mode. Valid values:</p>
     * <ul>
     * <li>0: Normal shutdown.</li>
     * <li>1: Immediate shutdown.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("StopMode")
    public String stopMode;

    public static SetResellerUserStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        SetResellerUserStatusRequest self = new SetResellerUserStatusRequest();
        return TeaModel.build(map, self);
    }

    public SetResellerUserStatusRequest setBusinessType(String businessType) {
        this.businessType = businessType;
        return this;
    }
    public String getBusinessType() {
        return this.businessType;
    }

    public SetResellerUserStatusRequest setOwnerId(String ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public String getOwnerId() {
        return this.ownerId;
    }

    public SetResellerUserStatusRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public SetResellerUserStatusRequest setStopMode(String stopMode) {
        this.stopMode = stopMode;
        return this;
    }
    public String getStopMode() {
        return this.stopMode;
    }

}
