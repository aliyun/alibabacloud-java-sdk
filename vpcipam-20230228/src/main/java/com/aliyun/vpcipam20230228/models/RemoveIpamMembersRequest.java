// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vpcipam20230228.models;

import com.aliyun.tea.*;

public class RemoveIpamMembersRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the token, but you must make sure that the token is unique among different requests. The client token can contain only ASCII characters. Note: If you do not specify this parameter, the system automatically uses the RequestId of the API request as the client token. The RequestId of each API request may be different.</p>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-12d3-a456-426655440000</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to only precheck the request. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Sends a precheck request. The members managed by the IPAM trusted service are not removed. The system checks whether required parameters are specified, the request format is valid, and service limits are met. If the request fails the precheck, the corresponding error is returned. If the request passes the precheck, the DryRunOperation error code is returned.</li>
     * <li><strong>false</strong> (default): Sends a regular request. If the request passes the precheck, an HTTP 2xx status code is returned and the members managed by the IPAM trusted service are removed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The members managed by the IPAM trusted service.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Members")
    public java.util.List<RemoveIpamMembersRequestMembers> members;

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

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static RemoveIpamMembersRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveIpamMembersRequest self = new RemoveIpamMembersRequest();
        return TeaModel.build(map, self);
    }

    public RemoveIpamMembersRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public RemoveIpamMembersRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public RemoveIpamMembersRequest setMembers(java.util.List<RemoveIpamMembersRequestMembers> members) {
        this.members = members;
        return this;
    }
    public java.util.List<RemoveIpamMembersRequestMembers> getMembers() {
        return this.members;
    }

    public RemoveIpamMembersRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public RemoveIpamMembersRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public RemoveIpamMembersRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public RemoveIpamMembersRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public RemoveIpamMembersRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public static class RemoveIpamMembersRequestMembers extends TeaModel {
        /**
         * <p>The ID of the member.</p>
         * <ul>
         * <li><p><strong>Folder ID</strong>: The ID of the folder.</p>
         * </li>
         * <li><p><strong>Account UID</strong>: The UID of the member accounts in the resource directory.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>fd-ccccncASqa</p>
         */
        @NameInMap("MemberId")
        public String memberId;

        /**
         * <p>The type of the member. Valid values:</p>
         * <ul>
         * <li><p><strong>Folder</strong>: folder</p>
         * </li>
         * <li><p><strong>Account</strong>: member accounts in the resource directory</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Folder</p>
         */
        @NameInMap("MemberType")
        public String memberType;

        public static RemoveIpamMembersRequestMembers build(java.util.Map<String, ?> map) throws Exception {
            RemoveIpamMembersRequestMembers self = new RemoveIpamMembersRequestMembers();
            return TeaModel.build(map, self);
        }

        public RemoveIpamMembersRequestMembers setMemberId(String memberId) {
            this.memberId = memberId;
            return this;
        }
        public String getMemberId() {
            return this.memberId;
        }

        public RemoveIpamMembersRequestMembers setMemberType(String memberType) {
            this.memberType = memberType;
            return this;
        }
        public String getMemberType() {
            return this.memberType;
        }

    }

}
