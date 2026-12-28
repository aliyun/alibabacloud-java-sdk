// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeSyncAssetTaskListRequest extends TeaModel {
    /**
     * <p>Specifies the page number of the returned page. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The end timestamp of the IDC scan task to query. Unit: milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1662430077000</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>Specifies the maximum number of entries to return on each page during paging for a paged query. Default value: 20. If this parameter is left empty, 20 entries are returned by default.</p>
     * <blockquote>
     * <p>Specify a value for PageSize.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The start timestamp of the IDC scan task to query. Unit: milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1652063828796</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    /**
     * <p>The task name.</p>
     * 
     * <strong>example:</strong>
     * <p>IDC_PROBE_SCAN***</p>
     */
    @NameInMap("TaskName")
    public String taskName;

    public static DescribeSyncAssetTaskListRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSyncAssetTaskListRequest self = new DescribeSyncAssetTaskListRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSyncAssetTaskListRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public DescribeSyncAssetTaskListRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public DescribeSyncAssetTaskListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeSyncAssetTaskListRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeSyncAssetTaskListRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public DescribeSyncAssetTaskListRequest setTaskName(String taskName) {
        this.taskName = taskName;
        return this;
    }
    public String getTaskName() {
        return this.taskName;
    }

}
