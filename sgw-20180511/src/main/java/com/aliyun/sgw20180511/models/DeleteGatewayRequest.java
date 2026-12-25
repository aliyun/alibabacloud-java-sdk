// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DeleteGatewayRequest extends TeaModel {
    /**
     * <p>The gateway ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-0001xv7je3580031****</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>The detailed reason for deleting the gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>Gateway testing completed, no longer needed</p>
     */
    @NameInMap("ReasonDetail")
    public String reasonDetail;

    /**
     * <p>The reason for deleting the gateway. Valid values:</p>
     * <ul>
     * <li>REASON1: The gateway costs are too high.</li>
     * <li>REASON2: The gateway was used for testing and is no longer needed.</li>
     * <li>REASON3: The features or performance of the gateway do not meet business requirements.</li>
     * <li>REASON4: You want to request new features for the gateway.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>REASON2</p>
     */
    @NameInMap("ReasonType")
    public String reasonType;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static DeleteGatewayRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteGatewayRequest self = new DeleteGatewayRequest();
        return TeaModel.build(map, self);
    }

    public DeleteGatewayRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public DeleteGatewayRequest setReasonDetail(String reasonDetail) {
        this.reasonDetail = reasonDetail;
        return this;
    }
    public String getReasonDetail() {
        return this.reasonDetail;
    }

    public DeleteGatewayRequest setReasonType(String reasonType) {
        this.reasonType = reasonType;
        return this;
    }
    public String getReasonType() {
        return this.reasonType;
    }

    public DeleteGatewayRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}
