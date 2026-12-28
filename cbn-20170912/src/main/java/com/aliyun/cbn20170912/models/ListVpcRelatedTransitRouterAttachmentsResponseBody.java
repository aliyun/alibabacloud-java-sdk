// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cbn20170912.models;

import com.aliyun.tea.*;

public class ListVpcRelatedTransitRouterAttachmentsResponseBody extends TeaModel {
    /**
     * <p>The maximum number of entries per page used in this query. This value is consistent with the pagination limit in the request and does not represent the actual number of entries returned on the current page. The number of entries on the current page is the length of the RelatedTransitRouterAttachments array.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token for querying the next page. A non-empty string indicates that there is a next page, and this value should be passed as is in the next request. An empty string indicates that the query is complete.</p>
     * 
     * <strong>example:</strong>
     * <p>97c506063332b770****************</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The list of transit router connections associated with the specified VPC.</p>
     */
    @NameInMap("RelatedTransitRouterAttachments")
    public java.util.List<ListVpcRelatedTransitRouterAttachmentsResponseBodyRelatedTransitRouterAttachments> relatedTransitRouterAttachments;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>01A2AADB-<strong><strong>-</strong></strong>-****-********F820</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of connections that meet the query conditions. This value does not change with the current page size.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListVpcRelatedTransitRouterAttachmentsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListVpcRelatedTransitRouterAttachmentsResponseBody self = new ListVpcRelatedTransitRouterAttachmentsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListVpcRelatedTransitRouterAttachmentsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListVpcRelatedTransitRouterAttachmentsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListVpcRelatedTransitRouterAttachmentsResponseBody setRelatedTransitRouterAttachments(java.util.List<ListVpcRelatedTransitRouterAttachmentsResponseBodyRelatedTransitRouterAttachments> relatedTransitRouterAttachments) {
        this.relatedTransitRouterAttachments = relatedTransitRouterAttachments;
        return this;
    }
    public java.util.List<ListVpcRelatedTransitRouterAttachmentsResponseBodyRelatedTransitRouterAttachments> getRelatedTransitRouterAttachments() {
        return this.relatedTransitRouterAttachments;
    }

    public ListVpcRelatedTransitRouterAttachmentsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListVpcRelatedTransitRouterAttachmentsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListVpcRelatedTransitRouterAttachmentsResponseBodyRelatedTransitRouterAttachments extends TeaModel {
        /**
         * <p>The ID of the CEN instance to which the connection belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cen-nzj7********gw1j3</p>
         */
        @NameInMap("CenId")
        public String cenId;

        /**
         * <p>The ID of the Alibaba Cloud account to which the Cloud Enterprise Network (CEN) instance of the connection belongs. This account may be different from the account to which the VPC belongs or the account of the caller.</p>
         * 
         * <strong>example:</strong>
         * <p>111527******5589</p>
         */
        @NameInMap("CenOwnerId")
        public Long cenOwnerId;

        /**
         * <p>The time when the transit router connection was created. The time is displayed in ISO 8601 standard format and in UTC. Format: YYYY-MM-DDThh:mmZ.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-18T05:35Z</p>
         */
        @NameInMap("CreationTime")
        public String creationTime;

        /**
         * <p>The type of the resource associated with the connection. For example, VPC indicates a virtual private cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>VPC</p>
         */
        @NameInMap("ResourceType")
        public String resourceType;

        /**
         * <p>The status of the transit router connection.</p>
         * 
         * <strong>example:</strong>
         * <p>Attached</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The description of the transit router connection.</p>
         * 
         * <strong>example:</strong>
         * <p>Transit router connection used to connect the business VPC</p>
         */
        @NameInMap("TransitRouterAttachmentDescription")
        public String transitRouterAttachmentDescription;

        /**
         * <p>The ID of the transit router connection.</p>
         * 
         * <strong>example:</strong>
         * <p>tr-attach-l6nm********q4dil</p>
         */
        @NameInMap("TransitRouterAttachmentId")
        public String transitRouterAttachmentId;

        /**
         * <p>The name of the transit router connection.</p>
         * 
         * <strong>example:</strong>
         * <p>business-vpc-attachment</p>
         */
        @NameInMap("TransitRouterAttachmentName")
        public String transitRouterAttachmentName;

        /**
         * <p>The ID of the transit router instance to which the connection belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>tr-hn3i********aau</p>
         */
        @NameInMap("TransitRouterId")
        public String transitRouterId;

        public static ListVpcRelatedTransitRouterAttachmentsResponseBodyRelatedTransitRouterAttachments build(java.util.Map<String, ?> map) throws Exception {
            ListVpcRelatedTransitRouterAttachmentsResponseBodyRelatedTransitRouterAttachments self = new ListVpcRelatedTransitRouterAttachmentsResponseBodyRelatedTransitRouterAttachments();
            return TeaModel.build(map, self);
        }

        public ListVpcRelatedTransitRouterAttachmentsResponseBodyRelatedTransitRouterAttachments setCenId(String cenId) {
            this.cenId = cenId;
            return this;
        }
        public String getCenId() {
            return this.cenId;
        }

        public ListVpcRelatedTransitRouterAttachmentsResponseBodyRelatedTransitRouterAttachments setCenOwnerId(Long cenOwnerId) {
            this.cenOwnerId = cenOwnerId;
            return this;
        }
        public Long getCenOwnerId() {
            return this.cenOwnerId;
        }

        public ListVpcRelatedTransitRouterAttachmentsResponseBodyRelatedTransitRouterAttachments setCreationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public String getCreationTime() {
            return this.creationTime;
        }

        public ListVpcRelatedTransitRouterAttachmentsResponseBodyRelatedTransitRouterAttachments setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public ListVpcRelatedTransitRouterAttachmentsResponseBodyRelatedTransitRouterAttachments setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListVpcRelatedTransitRouterAttachmentsResponseBodyRelatedTransitRouterAttachments setTransitRouterAttachmentDescription(String transitRouterAttachmentDescription) {
            this.transitRouterAttachmentDescription = transitRouterAttachmentDescription;
            return this;
        }
        public String getTransitRouterAttachmentDescription() {
            return this.transitRouterAttachmentDescription;
        }

        public ListVpcRelatedTransitRouterAttachmentsResponseBodyRelatedTransitRouterAttachments setTransitRouterAttachmentId(String transitRouterAttachmentId) {
            this.transitRouterAttachmentId = transitRouterAttachmentId;
            return this;
        }
        public String getTransitRouterAttachmentId() {
            return this.transitRouterAttachmentId;
        }

        public ListVpcRelatedTransitRouterAttachmentsResponseBodyRelatedTransitRouterAttachments setTransitRouterAttachmentName(String transitRouterAttachmentName) {
            this.transitRouterAttachmentName = transitRouterAttachmentName;
            return this;
        }
        public String getTransitRouterAttachmentName() {
            return this.transitRouterAttachmentName;
        }

        public ListVpcRelatedTransitRouterAttachmentsResponseBodyRelatedTransitRouterAttachments setTransitRouterId(String transitRouterId) {
            this.transitRouterId = transitRouterId;
            return this;
        }
        public String getTransitRouterId() {
            return this.transitRouterId;
        }

    }

}
