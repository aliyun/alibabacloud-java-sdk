// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeNotificationStrategyListResponseBody extends TeaModel {
    /**
     * <p>The list of notification policies returned for the current query.</p>
     */
    @NameInMap("DataList")
    public java.util.List<NotificationStrategy> dataList;

    /**
     * <p>The page number of the returned results.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Page")
    public Integer page;

    /**
     * <p>The maximum number of records returned for the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>12B3CD4E-5F67-4AB8-B9C0-1D2EF3456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries that meet the query conditions. This parameter is optional and is not returned by default.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static DescribeNotificationStrategyListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeNotificationStrategyListResponseBody self = new DescribeNotificationStrategyListResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeNotificationStrategyListResponseBody setDataList(java.util.List<NotificationStrategy> dataList) {
        this.dataList = dataList;
        return this;
    }
    public java.util.List<NotificationStrategy> getDataList() {
        return this.dataList;
    }

    public DescribeNotificationStrategyListResponseBody setPage(Integer page) {
        this.page = page;
        return this;
    }
    public Integer getPage() {
        return this.page;
    }

    public DescribeNotificationStrategyListResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeNotificationStrategyListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeNotificationStrategyListResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

}
