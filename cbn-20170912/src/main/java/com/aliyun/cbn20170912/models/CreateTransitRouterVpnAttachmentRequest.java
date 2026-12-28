// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cbn20170912.models;

import com.aliyun.tea.*;

public class CreateTransitRouterVpnAttachmentRequest extends TeaModel {
    /**
     * <p>Specifies whether to allow the transit router instance to automatically publish a route entry to the IPsec connection. The transit router is used to forward traffic and perform routing. Valid values:</p>
     * <ul>
     * <li><strong>true</strong> (default): yes.</li>
     * <li><strong>false</strong>: no.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("AutoPublishRouteEnabled")
    public Boolean autoPublishRouteEnabled;

    /**
     * <p>The Cloud Enterprise Network (CEN) instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cen-rsgxs8ng2awen2****</p>
     */
    @NameInMap("CenId")
    public String cenId;

    /**
     * <p>The billing method.</p>
     * <p>Valid value: <strong>POSTPAY</strong> (default), which indicates that you are charged based on usage.</p>
     * 
     * <strong>example:</strong>
     * <p>POSTPAY</p>
     */
    @NameInMap("ChargeType")
    public String chargeType;

    /**
     * <p>The client token that is used to ensure the idempotence of the request.</p>
     * <p>You can use the client to generate the value, but you must make sure that the value is unique among different requests. The client token can contain only ASCII characters.</p>
     * <blockquote>
     * <p>If you do not specify this parameter, the system automatically uses the <strong>RequestId</strong> of the API request as the <strong>ClientToken</strong>. The <strong>RequestId</strong> of each API request is unique.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-12d3-a456-42665544****</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to only precheck the request. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: prechecks the request without creating the VPN connection. The system checks whether the required parameters are specified, the request format, and the service limits. If the request fails the precheck, the corresponding error is returned. If the request passes the precheck, the <code>DryRunOperation</code> error code is returned.</li>
     * <li><strong>false</strong> (default): sends the request. If the request passes the precheck, the VPN connection is created.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The region ID of the transit router.</p>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/132080.html">DescribeChildInstanceRegions</a> operation to query region IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The tags.</p>
     * <p>You can specify up to 20 tags at a time.</p>
     */
    @NameInMap("Tag")
    public java.util.List<CreateTransitRouterVpnAttachmentRequestTag> tag;

    /**
     * <p>The description of the VPN connection.</p>
     * <p>The description must be 1 to 256 characters in length, and cannot start with http:// or https://. It can be left empty.</p>
     * 
     * <strong>example:</strong>
     * <p>desctest</p>
     */
    @NameInMap("TransitRouterAttachmentDescription")
    public String transitRouterAttachmentDescription;

    /**
     * <p>The name of the VPN connection.</p>
     * <p>The name must be 1 to 128 characters in length, and cannot start with http:// or https://. It can be left empty.</p>
     * 
     * <strong>example:</strong>
     * <p>nametest</p>
     */
    @NameInMap("TransitRouterAttachmentName")
    public String transitRouterAttachmentName;

    /**
     * <p>The ID of the transit router instance. The transit router is used to forward traffic and perform routing.</p>
     * 
     * <strong>example:</strong>
     * <p>tr-p0wm740vjnbaprv0m****</p>
     */
    @NameInMap("TransitRouterId")
    public String transitRouterId;

    /**
     * <p>The ID of the IPsec connection.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vco-p0w042cqwvlhl4zyw****</p>
     */
    @NameInMap("VpnId")
    public String vpnId;

    /**
     * <p>The ID of the Alibaba Cloud account to which the IPsec connection belongs.</p>
     * <ul>
     * <li>If you do not specify this parameter, the current logon Alibaba Cloud account ID is used by default.</li>
     * <li>This parameter is required if you want to connect to an IPsec connection that belongs to a different Alibaba Cloud account.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1210123456123456</p>
     */
    @NameInMap("VpnOwnerId")
    public Long vpnOwnerId;

    /**
     * <p>The zone ID of the current region.</p>
     * <p>The system creates resources in the specified zone.</p>
     * <blockquote>
     * <p>If the associated IPsec connection uses the dual-tunnel mode, leave this parameter empty.</p>
     * </blockquote>
     */
    @NameInMap("Zone")
    public java.util.List<CreateTransitRouterVpnAttachmentRequestZone> zone;

    public static CreateTransitRouterVpnAttachmentRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateTransitRouterVpnAttachmentRequest self = new CreateTransitRouterVpnAttachmentRequest();
        return TeaModel.build(map, self);
    }

    public CreateTransitRouterVpnAttachmentRequest setAutoPublishRouteEnabled(Boolean autoPublishRouteEnabled) {
        this.autoPublishRouteEnabled = autoPublishRouteEnabled;
        return this;
    }
    public Boolean getAutoPublishRouteEnabled() {
        return this.autoPublishRouteEnabled;
    }

    public CreateTransitRouterVpnAttachmentRequest setCenId(String cenId) {
        this.cenId = cenId;
        return this;
    }
    public String getCenId() {
        return this.cenId;
    }

    public CreateTransitRouterVpnAttachmentRequest setChargeType(String chargeType) {
        this.chargeType = chargeType;
        return this;
    }
    public String getChargeType() {
        return this.chargeType;
    }

    public CreateTransitRouterVpnAttachmentRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateTransitRouterVpnAttachmentRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public CreateTransitRouterVpnAttachmentRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public CreateTransitRouterVpnAttachmentRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateTransitRouterVpnAttachmentRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateTransitRouterVpnAttachmentRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public CreateTransitRouterVpnAttachmentRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public CreateTransitRouterVpnAttachmentRequest setTag(java.util.List<CreateTransitRouterVpnAttachmentRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<CreateTransitRouterVpnAttachmentRequestTag> getTag() {
        return this.tag;
    }

    public CreateTransitRouterVpnAttachmentRequest setTransitRouterAttachmentDescription(String transitRouterAttachmentDescription) {
        this.transitRouterAttachmentDescription = transitRouterAttachmentDescription;
        return this;
    }
    public String getTransitRouterAttachmentDescription() {
        return this.transitRouterAttachmentDescription;
    }

    public CreateTransitRouterVpnAttachmentRequest setTransitRouterAttachmentName(String transitRouterAttachmentName) {
        this.transitRouterAttachmentName = transitRouterAttachmentName;
        return this;
    }
    public String getTransitRouterAttachmentName() {
        return this.transitRouterAttachmentName;
    }

    public CreateTransitRouterVpnAttachmentRequest setTransitRouterId(String transitRouterId) {
        this.transitRouterId = transitRouterId;
        return this;
    }
    public String getTransitRouterId() {
        return this.transitRouterId;
    }

    public CreateTransitRouterVpnAttachmentRequest setVpnId(String vpnId) {
        this.vpnId = vpnId;
        return this;
    }
    public String getVpnId() {
        return this.vpnId;
    }

    public CreateTransitRouterVpnAttachmentRequest setVpnOwnerId(Long vpnOwnerId) {
        this.vpnOwnerId = vpnOwnerId;
        return this;
    }
    public Long getVpnOwnerId() {
        return this.vpnOwnerId;
    }

    public CreateTransitRouterVpnAttachmentRequest setZone(java.util.List<CreateTransitRouterVpnAttachmentRequestZone> zone) {
        this.zone = zone;
        return this;
    }
    public java.util.List<CreateTransitRouterVpnAttachmentRequestZone> getZone() {
        return this.zone;
    }

    public static class CreateTransitRouterVpnAttachmentRequestTag extends TeaModel {
        /**
         * <p>The tag key.</p>
         * <p>The tag key cannot be an empty string. It can be up to 64 characters in length, and cannot start with <code>aliyun</code> or <code>acs:</code>. It cannot contain <code>http://</code> or <code>https://</code>.</p>
         * <p>You can specify up to 20 tag keys at a time.</p>
         * 
         * <strong>example:</strong>
         * <p>TagKey</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value.</p>
         * <p>The tag value cannot be empty. It can be up to 128 characters in length, and cannot start with aliyun or acs:. It cannot contain http:// or https://.</p>
         * <p>Each tag key corresponds to a tag value. You can specify up to 20 tag values at a time.</p>
         * 
         * <strong>example:</strong>
         * <p>TagValue</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateTransitRouterVpnAttachmentRequestTag build(java.util.Map<String, ?> map) throws Exception {
            CreateTransitRouterVpnAttachmentRequestTag self = new CreateTransitRouterVpnAttachmentRequestTag();
            return TeaModel.build(map, self);
        }

        public CreateTransitRouterVpnAttachmentRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateTransitRouterVpnAttachmentRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateTransitRouterVpnAttachmentRequestZone extends TeaModel {
        /**
         * <p>The zone ID.</p>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/261356.html">ListTransitRouterAvailableResource</a> operation to query zone IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-h</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static CreateTransitRouterVpnAttachmentRequestZone build(java.util.Map<String, ?> map) throws Exception {
            CreateTransitRouterVpnAttachmentRequestZone self = new CreateTransitRouterVpnAttachmentRequestZone();
            return TeaModel.build(map, self);
        }

        public CreateTransitRouterVpnAttachmentRequestZone setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

}
