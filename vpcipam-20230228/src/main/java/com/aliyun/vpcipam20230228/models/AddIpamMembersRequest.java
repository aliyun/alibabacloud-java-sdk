// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vpcipam20230228.models;

import com.aliyun.tea.*;

public class AddIpamMembersRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request.</p>
     * <p>You can use the client to generate the value, but you must ensure that it is unique among different requests. The client token can contain only ASCII characters.</p>
     * <blockquote>
     * <p>If you do not specify this parameter, the system automatically uses the <strong>RequestId</strong> of the API request as the <strong>ClientToken</strong>. The <strong>RequestId</strong> of each API request may be different.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-12d3-a456-426655440000</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to only precheck the request. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: sends a check request. Members are not added to be managed by the IPAM trusted service. The system checks whether required parameters are specified, the request format is valid, and service limits are met. If the request fails the check, an error is returned. If the request passes the check, the DryRunOperation error code is returned.</li>
     * <li><strong>false</strong> (default): sends a regular request. If the request passes the check, an HTTP 2xx status code is returned and members are added to be managed by the IPAM trusted service.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The members to be managed by the IPAM trusted service.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Members")
    public java.util.List<AddIpamMembersRequestMembers> members;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The ID of the region where IPAM is hosted.</p>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/36063.html">DescribeRegions</a> operation to query region IDs.</p>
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

    public static AddIpamMembersRequest build(java.util.Map<String, ?> map) throws Exception {
        AddIpamMembersRequest self = new AddIpamMembersRequest();
        return TeaModel.build(map, self);
    }

    public AddIpamMembersRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public AddIpamMembersRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public AddIpamMembersRequest setMembers(java.util.List<AddIpamMembersRequestMembers> members) {
        this.members = members;
        return this;
    }
    public java.util.List<AddIpamMembersRequestMembers> getMembers() {
        return this.members;
    }

    public AddIpamMembersRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public AddIpamMembersRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public AddIpamMembersRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public AddIpamMembersRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public AddIpamMembersRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public static class AddIpamMembersRequestMembers extends TeaModel {
        /**
         * <p>The ID of the member.</p>
         * <ul>
         * <li><p><strong>Folder ID</strong>: the ID of the folder.</p>
         * </li>
         * <li><p><strong>Account UID</strong>: the UID of the member accounts in the resource directory.</p>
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
         * <li><p><strong>Folder</strong>: folder.</p>
         * </li>
         * <li><p><strong>Account</strong>: member accounts in the resource directory.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Folder</p>
         */
        @NameInMap("MemberType")
        public String memberType;

        public static AddIpamMembersRequestMembers build(java.util.Map<String, ?> map) throws Exception {
            AddIpamMembersRequestMembers self = new AddIpamMembersRequestMembers();
            return TeaModel.build(map, self);
        }

        public AddIpamMembersRequestMembers setMemberId(String memberId) {
            this.memberId = memberId;
            return this;
        }
        public String getMemberId() {
            return this.memberId;
        }

        public AddIpamMembersRequestMembers setMemberType(String memberType) {
            this.memberType = memberType;
            return this;
        }
        public String getMemberType() {
            return this.memberType;
        }

    }

}
