// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListDisasterRecoveriesRequest extends TeaModel {
    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Long pageNumber;

    /**
     * <p>The maximum number of projects to return per page. Default value: 10. The value must be greater than 0. If the value exceeds 50, it is processed as 50.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The project name for fuzzy filtering. If omitted, all matching projects are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>sales</p>
     */
    @NameInMap("projectName")
    public String projectName;

    /**
     * <p>The region ID. If omitted, the region of the current request is used.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("region")
    public String region;

    public static ListDisasterRecoveriesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDisasterRecoveriesRequest self = new ListDisasterRecoveriesRequest();
        return TeaModel.build(map, self);
    }

    public ListDisasterRecoveriesRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListDisasterRecoveriesRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListDisasterRecoveriesRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public ListDisasterRecoveriesRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

}
