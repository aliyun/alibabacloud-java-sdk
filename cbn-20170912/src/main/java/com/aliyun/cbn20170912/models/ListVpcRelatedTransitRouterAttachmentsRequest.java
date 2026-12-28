// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cbn20170912.models;

import com.aliyun.tea.*;

public class ListVpcRelatedTransitRouterAttachmentsRequest extends TeaModel {
    /**
     * <p>The maximum number of entries to return per page in a paged query. Valid values: 1 to 100. Default value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The paging token for a paged query. For the first query, you can omit this parameter or pass an empty character string. To query the next page, pass the non-empty NextToken returned in the previous response as is. Do not construct or modify the token.</p>
     * 
     * <strong>example:</strong>
     * <p>97c506063332b770****************</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The ID of the region where the transit router is deployed. The example value cn-shanghai applies to the China (Shanghai) region.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the virtual private cloud (VPC) instance for which you want to query associated connections.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-hn3d********ml8i43</p>
     */
    @NameInMap("ResourceId")
    public String resourceId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The status used to filter transit router connections.</p>
     * 
     * <strong>example:</strong>
     * <p>Attached</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The ID of the transit router instance used to filter connections.</p>
     * 
     * <strong>example:</strong>
     * <p>tr-hn3i********aau</p>
     */
    @NameInMap("TrInstanceId")
    public String trInstanceId;

    /**
     * <p>The ID of the transit router connection to query.</p>
     * 
     * <strong>example:</strong>
     * <p>tr-attach-l6nm********q4dil</p>
     */
    @NameInMap("TransitRouterAttachmentId")
    public String transitRouterAttachmentId;

    public static ListVpcRelatedTransitRouterAttachmentsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListVpcRelatedTransitRouterAttachmentsRequest self = new ListVpcRelatedTransitRouterAttachmentsRequest();
        return TeaModel.build(map, self);
    }

    public ListVpcRelatedTransitRouterAttachmentsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListVpcRelatedTransitRouterAttachmentsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListVpcRelatedTransitRouterAttachmentsRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public ListVpcRelatedTransitRouterAttachmentsRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public ListVpcRelatedTransitRouterAttachmentsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListVpcRelatedTransitRouterAttachmentsRequest setResourceId(String resourceId) {
        this.resourceId = resourceId;
        return this;
    }
    public String getResourceId() {
        return this.resourceId;
    }

    public ListVpcRelatedTransitRouterAttachmentsRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public ListVpcRelatedTransitRouterAttachmentsRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public ListVpcRelatedTransitRouterAttachmentsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListVpcRelatedTransitRouterAttachmentsRequest setTrInstanceId(String trInstanceId) {
        this.trInstanceId = trInstanceId;
        return this;
    }
    public String getTrInstanceId() {
        return this.trInstanceId;
    }

    public ListVpcRelatedTransitRouterAttachmentsRequest setTransitRouterAttachmentId(String transitRouterAttachmentId) {
        this.transitRouterAttachmentId = transitRouterAttachmentId;
        return this;
    }
    public String getTransitRouterAttachmentId() {
        return this.transitRouterAttachmentId;
    }

}
