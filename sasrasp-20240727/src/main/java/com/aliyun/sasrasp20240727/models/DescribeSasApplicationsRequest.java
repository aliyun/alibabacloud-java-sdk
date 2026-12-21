// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727.models;

import com.aliyun.tea.*;

public class DescribeSasApplicationsRequest extends TeaModel {
    /**
     * <p>The name of the application group.</p>
     * 
     * <strong>example:</strong>
     * <p>open-iam</p>
     */
    @NameInMap("ApplicationName")
    public String applicationName;

    /**
     * <p>Specifies whether to exclude application groups that have IP tasks. When determining whether an IP task exists, the access mode and rule enabling status are not distinguished. Valid values:</p>
     * <ul>
     * <li>true: Exclude.</li>
     * <li>false: Do not exclude.</li>
     * </ul>
     */
    @NameInMap("ExcludeHasIpTask")
    public Boolean excludeHasIpTask;

    /**
     * <p>A compatibility parameter. Specifying this parameter does not affect pagination or the number of returned entries. Pagination is controlled by PageNumber and PageSize.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>A compatibility parameter. This parameter does not take effect.</p>
     * 
     * <strong>example:</strong>
     * <p>null</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The number of application groups to return on each page. Valid values: 1 to 100. Default value: 10.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    /**
     * <p>The protection pattern. Valid values:</p>
     * <ul>
     * <li>monitor: Monitoring.</li>
     * <li>block: Blocking.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>block</p>
     */
    @NameInMap("ProtectionMode")
    public String protectionMode;

    /**
     * <p>The protection status. Valid values:</p>
     * <ul>
     * <li>true: Enabled.</li>
     * <li>false: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ProtectionSwitch")
    public Boolean protectionSwitch;

    /**
     * <p>The application language.</p>
     * 
     * <strong>example:</strong>
     * <p>php</p>
     */
    @NameInMap("RaspType")
    public String raspType;

    /**
     * <p>The sort field. Valid values:</p>
     * <ul>
     * <li>authorizedProcess: The number of authorized processes.</li>
     * <li>accessedProcess: The number of accessed processes.</li>
     * <li>attackCount: The attack statistics.</li>
     * </ul>
     * <p>The number of processes is counted based on active instances. The attack statistics indicate the number of alerts in the last 30 days. If this parameter is not specified, the application groups are sorted in descending order of creation time, with the most recently created application groups displayed first. If a sort field is specified, a maximum of 10,000 matched application groups are sorted and paginated.</p>
     * 
     * <strong>example:</strong>
     * <p>attackCount</p>
     */
    @NameInMap("SortField")
    public String sortField;

    /**
     * <p>The sort order. Valid values:</p>
     * <ul>
     * <li>asc: Ascending order.</li>
     * <li>desc: Descending order.</li>
     * </ul>
     * <p>Default value: desc.</p>
     * 
     * <strong>example:</strong>
     * <p>desc</p>
     */
    @NameInMap("SortOrder")
    public String sortOrder;

    public static DescribeSasApplicationsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasApplicationsRequest self = new DescribeSasApplicationsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSasApplicationsRequest setApplicationName(String applicationName) {
        this.applicationName = applicationName;
        return this;
    }
    public String getApplicationName() {
        return this.applicationName;
    }

    public DescribeSasApplicationsRequest setExcludeHasIpTask(Boolean excludeHasIpTask) {
        this.excludeHasIpTask = excludeHasIpTask;
        return this;
    }
    public Boolean getExcludeHasIpTask() {
        return this.excludeHasIpTask;
    }

    public DescribeSasApplicationsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeSasApplicationsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeSasApplicationsRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribeSasApplicationsRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public DescribeSasApplicationsRequest setProtectionMode(String protectionMode) {
        this.protectionMode = protectionMode;
        return this;
    }
    public String getProtectionMode() {
        return this.protectionMode;
    }

    public DescribeSasApplicationsRequest setProtectionSwitch(Boolean protectionSwitch) {
        this.protectionSwitch = protectionSwitch;
        return this;
    }
    public Boolean getProtectionSwitch() {
        return this.protectionSwitch;
    }

    public DescribeSasApplicationsRequest setRaspType(String raspType) {
        this.raspType = raspType;
        return this;
    }
    public String getRaspType() {
        return this.raspType;
    }

    public DescribeSasApplicationsRequest setSortField(String sortField) {
        this.sortField = sortField;
        return this;
    }
    public String getSortField() {
        return this.sortField;
    }

    public DescribeSasApplicationsRequest setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
        return this;
    }
    public String getSortOrder() {
        return this.sortOrder;
    }

}
