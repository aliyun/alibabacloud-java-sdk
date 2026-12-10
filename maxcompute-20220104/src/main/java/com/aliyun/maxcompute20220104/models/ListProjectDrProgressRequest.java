// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListProjectDrProgressRequest extends TeaModel {
    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Long pageNumber;

    /**
     * <p>The maximum number of entries to return per page. Default value: 10. The value must be greater than 0. If the value exceeds 50, the system uses 50.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>Filters projects by name using fuzzy match. For example, if you specify sales, the system matches demo_sales_prod. If you omit this parameter, the system queries eligible projects in the current tenant and region.</p>
     * 
     * <strong>example:</strong>
     * <p>sales</p>
     */
    @NameInMap("projectName")
    public String projectName;

    /**
     * <p>The region of the projects to query. The server obtains the region from the request context. You can omit this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("region")
    public String region;

    public static ListProjectDrProgressRequest build(java.util.Map<String, ?> map) throws Exception {
        ListProjectDrProgressRequest self = new ListProjectDrProgressRequest();
        return TeaModel.build(map, self);
    }

    public ListProjectDrProgressRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListProjectDrProgressRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListProjectDrProgressRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public ListProjectDrProgressRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

}
