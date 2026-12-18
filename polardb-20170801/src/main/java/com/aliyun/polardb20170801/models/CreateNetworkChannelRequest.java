// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class CreateNetworkChannelRequest extends TeaModel {
    /**
     * <p>The name of the network channel. The name can contain lowercase letters, digits, and underscores (_). It must start and end with a letter or a digit, and can be up to 64 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ch4</p>
     */
    @NameInMap("ChannelName")
    public String channelName;

    /**
     * <p>The client token that is used to ensure the idempotence of the request and prevent duplicate submissions. You can generate the token on the client side. The token must be unique across different requests and is case-sensitive. The token can contain up to 64 ASCII characters.</p>
     * 
     * <strong>example:</strong>
     * <p>6000170000591aed949d0f5********************</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The name of the source instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pc-*****************</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The managed reverse endpoint. This parameter is used only in reverse access scenarios for self-managed ECS instances.</p>
     * 
     * <strong>example:</strong>
     * <p>ep-2z********</p>
     */
    @NameInMap("EndpointId")
    public String endpointId;

    /**
     * <p>The description.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Notes")
    public String notes;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>Specifies whether to rebuild an existing channel in place if a channel with the same name already exists. Default value: false. If a channel with the same name already exists and this parameter is set to false, the InvalidChannelName.Existed error is returned. If this parameter is set to true, the existing channel is rebuilt in place. The rebuild retains the existing type and destination configurations of the channel, and no destination-related parameters are accepted.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RebuildIfExists")
    public Boolean rebuildIfExists;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-re*********</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The security group that is associated when the first reverse endpoint is created in the VPC.</p>
     * 
     * <strong>example:</strong>
     * <p>sg-2z********</p>
     */
    @NameInMap("SecurityGroupId")
    public String securityGroupId;

    /**
     * <p>The name of the target instance.</p>
     * 
     * <strong>example:</strong>
     * <p>pc-*****************</p>
     */
    @NameInMap("TargetDBClusterId")
    public String targetDBClusterId;

    /**
     * <p>The IP address of the target instance.</p>
     * 
     * <strong>example:</strong>
     * <p>192.<strong>.</strong>.46</p>
     */
    @NameInMap("TargetIp")
    public String targetIp;

    /**
     * <p>The port of the target instance.</p>
     * 
     * <strong>example:</strong>
     * <p>9032</p>
     */
    @NameInMap("TargetPort")
    public String targetPort;

    /**
     * <p>The ID of the VPC to which the endpoint belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-25cdvfeq58pl****</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    public static CreateNetworkChannelRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateNetworkChannelRequest self = new CreateNetworkChannelRequest();
        return TeaModel.build(map, self);
    }

    public CreateNetworkChannelRequest setChannelName(String channelName) {
        this.channelName = channelName;
        return this;
    }
    public String getChannelName() {
        return this.channelName;
    }

    public CreateNetworkChannelRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateNetworkChannelRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public CreateNetworkChannelRequest setEndpointId(String endpointId) {
        this.endpointId = endpointId;
        return this;
    }
    public String getEndpointId() {
        return this.endpointId;
    }

    public CreateNetworkChannelRequest setNotes(String notes) {
        this.notes = notes;
        return this;
    }
    public String getNotes() {
        return this.notes;
    }

    public CreateNetworkChannelRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public CreateNetworkChannelRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateNetworkChannelRequest setRebuildIfExists(Boolean rebuildIfExists) {
        this.rebuildIfExists = rebuildIfExists;
        return this;
    }
    public Boolean getRebuildIfExists() {
        return this.rebuildIfExists;
    }

    public CreateNetworkChannelRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateNetworkChannelRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateNetworkChannelRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public CreateNetworkChannelRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public CreateNetworkChannelRequest setSecurityGroupId(String securityGroupId) {
        this.securityGroupId = securityGroupId;
        return this;
    }
    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    public CreateNetworkChannelRequest setTargetDBClusterId(String targetDBClusterId) {
        this.targetDBClusterId = targetDBClusterId;
        return this;
    }
    public String getTargetDBClusterId() {
        return this.targetDBClusterId;
    }

    public CreateNetworkChannelRequest setTargetIp(String targetIp) {
        this.targetIp = targetIp;
        return this;
    }
    public String getTargetIp() {
        return this.targetIp;
    }

    public CreateNetworkChannelRequest setTargetPort(String targetPort) {
        this.targetPort = targetPort;
        return this;
    }
    public String getTargetPort() {
        return this.targetPort;
    }

    public CreateNetworkChannelRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

}
