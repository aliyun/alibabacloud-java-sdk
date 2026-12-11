// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vpc20160428.models;

import com.aliyun.tea.*;

public class GetAvailableVSwitchCidrRequest extends TeaModel {
    /**
     * <p>The mask length of the available vSwitch CIDR blocks to be queried.</p>
     * <p>Valid values: an integer less than or equal to 29.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>24</p>
     */
    @NameInMap("CidrMask")
    public Integer cidrMask;

    /**
     * <p>The maximum number of entries to return for this query. Default value: 5. Maximum value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The parent CIDR block, which is used to limit the allocation scope of available vSwitch CIDR blocks. </p>
     * <p>The value must be a CIDR block (primary or secondary) of the VPC or its subnet. The mask length must not be greater than the value of CidrMask. If this parameter is specified, the returned available vSwitch CIDR blocks are allocated within this parent CIDR block. If this parameter is not specified, the CIDR blocks are allocated from the primary and secondary CIDR blocks of the VPC in sequence by default.</p>
     * 
     * <strong>example:</strong>
     * <p>172.16.0.0/12</p>
     */
    @NameInMap("ParentCidrBlock")
    public String parentCidrBlock;

    /**
     * <p>The region ID of the VPC.</p>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/36063.html">DescribeRegions</a> operation to obtain the region ID.</p>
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

    /**
     * <p>The ID of the VPC for which you want to query available vSwitch CIDR blocks.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-bp1b1xjllp3ve5yze****</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    public static GetAvailableVSwitchCidrRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAvailableVSwitchCidrRequest self = new GetAvailableVSwitchCidrRequest();
        return TeaModel.build(map, self);
    }

    public GetAvailableVSwitchCidrRequest setCidrMask(Integer cidrMask) {
        this.cidrMask = cidrMask;
        return this;
    }
    public Integer getCidrMask() {
        return this.cidrMask;
    }

    public GetAvailableVSwitchCidrRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public GetAvailableVSwitchCidrRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public GetAvailableVSwitchCidrRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public GetAvailableVSwitchCidrRequest setParentCidrBlock(String parentCidrBlock) {
        this.parentCidrBlock = parentCidrBlock;
        return this;
    }
    public String getParentCidrBlock() {
        return this.parentCidrBlock;
    }

    public GetAvailableVSwitchCidrRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public GetAvailableVSwitchCidrRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public GetAvailableVSwitchCidrRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public GetAvailableVSwitchCidrRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

}
