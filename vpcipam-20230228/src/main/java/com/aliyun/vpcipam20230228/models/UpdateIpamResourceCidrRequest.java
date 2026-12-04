// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vpcipam20230228.models;

import com.aliyun.tea.*;

public class UpdateIpamResourceCidrRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the value, but you must ensure that it is unique among different requests. The client token can contain only ASCII characters.</p>
     * <blockquote>
     * <p>If you do not specify this parameter, the system automatically uses the RequestId of the API request as the ClientToken. The RequestId of each API request is different.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-12d3-a456-426655440000</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The instance ID of the current IPAM scope to which the resource belongs. Only IPAM scopes of the private network type are supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ipam-scope-glfmcyldpm8lsy****</p>
     */
    @NameInMap("CurrentIpamScopeId")
    public String currentIpamScopeId;

    /**
     * <p>The instance ID of the destination IPAM scope to which you want to shift the resource. Only IPAM scopes of the private network type are supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ipam-scope-8wiontzmiy6cg0****</p>
     */
    @NameInMap("DestinationIpamScopeId")
    public String destinationIpamScopeId;

    /**
     * <p>Specifies whether to perform a dry run. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: performs a dry run without moving the resources. The system checks the required parameters, request format, and service limits. If the request fails the check, the corresponding error is returned. If the request passes the check, the <code>DryRunOperation</code> error code is returned.</li>
     * <li><strong>false</strong> (default): sends the actual request. If the request passes the check, an HTTP 2xx status code is returned and the operation is performed.</li>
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
     * <p>The ID of the region where IPAM is hosted. You can call the <a href="https://help.aliyun.com/document_detail/36063.html">DescribeRegions</a> operation to query the region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The list of resources to be moved. You can move up to 20 resources in a single request.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Resource")
    public java.util.List<UpdateIpamResourceCidrRequestResource> resource;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static UpdateIpamResourceCidrRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateIpamResourceCidrRequest self = new UpdateIpamResourceCidrRequest();
        return TeaModel.build(map, self);
    }

    public UpdateIpamResourceCidrRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UpdateIpamResourceCidrRequest setCurrentIpamScopeId(String currentIpamScopeId) {
        this.currentIpamScopeId = currentIpamScopeId;
        return this;
    }
    public String getCurrentIpamScopeId() {
        return this.currentIpamScopeId;
    }

    public UpdateIpamResourceCidrRequest setDestinationIpamScopeId(String destinationIpamScopeId) {
        this.destinationIpamScopeId = destinationIpamScopeId;
        return this;
    }
    public String getDestinationIpamScopeId() {
        return this.destinationIpamScopeId;
    }

    public UpdateIpamResourceCidrRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public UpdateIpamResourceCidrRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public UpdateIpamResourceCidrRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public UpdateIpamResourceCidrRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public UpdateIpamResourceCidrRequest setResource(java.util.List<UpdateIpamResourceCidrRequestResource> resource) {
        this.resource = resource;
        return this;
    }
    public java.util.List<UpdateIpamResourceCidrRequestResource> getResource() {
        return this.resource;
    }

    public UpdateIpamResourceCidrRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public UpdateIpamResourceCidrRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public static class UpdateIpamResourceCidrRequestResource extends TeaModel {
        /**
         * <p>The CIDR block of the resource to be moved. Only IPv4 CIDR blocks are supported. IPv6 CIDR blocks cannot be moved.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.1.0/24</p>
         */
        @NameInMap("ResourceCidr")
        public String resourceCidr;

        /**
         * <p>The instance ID of the resource to shift. Only VPC-type resources support the shift operation. vSwitch-type resources shift together with the VPC-type resources.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp16qjewdsunr41m1****</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        public static UpdateIpamResourceCidrRequestResource build(java.util.Map<String, ?> map) throws Exception {
            UpdateIpamResourceCidrRequestResource self = new UpdateIpamResourceCidrRequestResource();
            return TeaModel.build(map, self);
        }

        public UpdateIpamResourceCidrRequestResource setResourceCidr(String resourceCidr) {
            this.resourceCidr = resourceCidr;
            return this;
        }
        public String getResourceCidr() {
            return this.resourceCidr;
        }

        public UpdateIpamResourceCidrRequestResource setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

    }

}
