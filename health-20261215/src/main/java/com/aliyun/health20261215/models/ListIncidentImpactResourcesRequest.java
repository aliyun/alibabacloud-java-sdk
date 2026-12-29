// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListIncidentImpactResourcesRequest extends TeaModel {
    /**
     * <p>事件单号</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("IncidentId")
    public String incidentId;

    /**
     * <p>页码，从1开始</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>每页条数</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>资源ID过滤</p>
     */
    @NameInMap("ResourceId")
    public String resourceId;

    public static ListIncidentImpactResourcesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentImpactResourcesRequest self = new ListIncidentImpactResourcesRequest();
        return TeaModel.build(map, self);
    }

    public ListIncidentImpactResourcesRequest setIncidentId(String incidentId) {
        this.incidentId = incidentId;
        return this;
    }
    public String getIncidentId() {
        return this.incidentId;
    }

    public ListIncidentImpactResourcesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListIncidentImpactResourcesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListIncidentImpactResourcesRequest setResourceId(String resourceId) {
        this.resourceId = resourceId;
        return this;
    }
    public String getResourceId() {
        return this.resourceId;
    }

}
