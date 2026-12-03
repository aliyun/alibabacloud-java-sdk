// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListTunnelRoutesRequest extends TeaModel {
    /**
     * <p>The page number, starting from 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Default value: 20. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The region where the cloud resource resides.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p>The field by which to sort the results. Valid values: CreateTime (creation time) and UpdateTime (update time). If you leave this parameter empty, the results are sorted by route ID. If the time values are the same, the results are sorted by route ID in the same direction.</p>
     * 
     * <strong>example:</strong>
     * <p>CreateTime</p>
     */
    @NameInMap("SortBy")
    public String sortBy;

    /**
     * <p>The sort order. Valid values: asc (ascending) and desc (descending). Default value: desc. This parameter also applies to queries for a single tunnel and all routes under the account.</p>
     * 
     * <strong>example:</strong>
     * <p>desc</p>
     */
    @NameInMap("SortOrder")
    public String sortOrder;

    /**
     * <p>The status of the tunnel route.</p>
     * 
     * <strong>example:</strong>
     * <p>active</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The type of the cloud resource.</p>
     * 
     * <strong>example:</strong>
     * <p>ECS</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>The ID of the VPC tunnel. If you leave this parameter empty, the routes of all tunnels under the current account are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890</p>
     */
    @NameInMap("VpcTunnelId")
    public Long vpcTunnelId;

    public static ListTunnelRoutesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTunnelRoutesRequest self = new ListTunnelRoutesRequest();
        return TeaModel.build(map, self);
    }

    public ListTunnelRoutesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListTunnelRoutesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListTunnelRoutesRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public ListTunnelRoutesRequest setSortBy(String sortBy) {
        this.sortBy = sortBy;
        return this;
    }
    public String getSortBy() {
        return this.sortBy;
    }

    public ListTunnelRoutesRequest setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
        return this;
    }
    public String getSortOrder() {
        return this.sortOrder;
    }

    public ListTunnelRoutesRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListTunnelRoutesRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public ListTunnelRoutesRequest setVpcTunnelId(Long vpcTunnelId) {
        this.vpcTunnelId = vpcTunnelId;
        return this;
    }
    public Long getVpcTunnelId() {
        return this.vpcTunnelId;
    }

}
