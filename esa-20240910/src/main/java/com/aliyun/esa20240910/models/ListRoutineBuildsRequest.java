// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListRoutineBuildsRequest extends TeaModel {
    /**
     * <p>The page number Settings for paging. Minimum value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageIndex")
    public Integer pageIndex;

    /**
     * <p>The number of entries to return on each page for paging. Valid values: 1 to 500.</p>
     * 
     * <strong>example:</strong>
     * <p>500</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The name of the ER.</p>
     * 
     * <strong>example:</strong>
     * <p>test-routine</p>
     */
    @NameInMap("RoutineName")
    public String routineName;

    /**
     * <p>The field used for sorting. By default, tasks are sorted by creation time. Valid values:</p>
     * <ul>
     * <li>CreateTime: Creation time.</li>
     * <li>ExpireTime: Expiration time.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CreateTime</p>
     */
    @NameInMap("SortBy")
    public String sortBy;

    /**
     * <p>The sort order. Default value: desc. Valid values:</p>
     * <ul>
     * <li>asc: Ascending order.</li>
     * <li>desc: Descending order.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>asc</p>
     */
    @NameInMap("SortOrder")
    public String sortOrder;

    /**
     * <p>The status of the build task. Valid values:</p>
     * <ul>
     * <li>int: Initialized.</li>
     * <li>pending: Preparing.</li>
     * <li>building: Building.</li>
     * <li>succeed: Succeeded.</li>
     * <li>failed: Failed.</li>
     * <li>canceled: Canceled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>canceled</p>
     */
    @NameInMap("Status")
    public String status;

    public static ListRoutineBuildsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListRoutineBuildsRequest self = new ListRoutineBuildsRequest();
        return TeaModel.build(map, self);
    }

    public ListRoutineBuildsRequest setPageIndex(Integer pageIndex) {
        this.pageIndex = pageIndex;
        return this;
    }
    public Integer getPageIndex() {
        return this.pageIndex;
    }

    public ListRoutineBuildsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListRoutineBuildsRequest setRoutineName(String routineName) {
        this.routineName = routineName;
        return this;
    }
    public String getRoutineName() {
        return this.routineName;
    }

    public ListRoutineBuildsRequest setSortBy(String sortBy) {
        this.sortBy = sortBy;
        return this;
    }
    public String getSortBy() {
        return this.sortBy;
    }

    public ListRoutineBuildsRequest setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
        return this;
    }
    public String getSortOrder() {
        return this.sortOrder;
    }

    public ListRoutineBuildsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
