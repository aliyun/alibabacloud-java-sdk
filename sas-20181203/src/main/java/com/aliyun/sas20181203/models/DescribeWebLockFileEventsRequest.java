// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeWebLockFileEventsRequest extends TeaModel {
    /**
     * <p>The page number of the returned results. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>Specifies whether the web tamper-proofing events to query are handled. Valid values:</p>
     * <ul>
     * <li><strong>n</strong>: unhandled</li>
     * <li><strong>y</strong>: handled</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>n</p>
     */
    @NameInMap("Dealed")
    public String dealed;

    /**
     * <p>The number of tamper-proofing events to return per page in a paged query. Default value: <strong>10</strong>, which indicates that 10 check results are displayed per page during paging.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The process name.</p>
     * 
     * <strong>example:</strong>
     * <p>sys_create</p>
     */
    @NameInMap("ProcessName")
    public String processName;

    /**
     * <p>The asset name.</p>
     * <blockquote>
     * <p>Call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to query the asset name.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>test-ecs</p>
     */
    @NameInMap("Remark")
    public String remark;

    /**
     * <p>The ID of the member accounts in the resource directory folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The start timestamp of the query.</p>
     * 
     * <strong>example:</strong>
     * <p>1660649981419</p>
     */
    @NameInMap("TsBegin")
    public Long tsBegin;

    /**
     * <p>The end timestamp of the query.</p>
     * 
     * <strong>example:</strong>
     * <p>1660649981419</p>
     */
    @NameInMap("TsEnd")
    public Long tsEnd;

    public static DescribeWebLockFileEventsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeWebLockFileEventsRequest self = new DescribeWebLockFileEventsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeWebLockFileEventsRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public DescribeWebLockFileEventsRequest setDealed(String dealed) {
        this.dealed = dealed;
        return this;
    }
    public String getDealed() {
        return this.dealed;
    }

    public DescribeWebLockFileEventsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeWebLockFileEventsRequest setProcessName(String processName) {
        this.processName = processName;
        return this;
    }
    public String getProcessName() {
        return this.processName;
    }

    public DescribeWebLockFileEventsRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public DescribeWebLockFileEventsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeWebLockFileEventsRequest setTsBegin(Long tsBegin) {
        this.tsBegin = tsBegin;
        return this;
    }
    public Long getTsBegin() {
        return this.tsBegin;
    }

    public DescribeWebLockFileEventsRequest setTsEnd(Long tsEnd) {
        this.tsEnd = tsEnd;
        return this;
    }
    public Long getTsEnd() {
        return this.tsEnd;
    }

}
