// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListCheckInstanceResultRequest extends TeaModel {
    /**
     * <p>The ID of the check item.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>23</p>
     */
    @NameInMap("CheckId")
    public Long checkId;

    /**
     * <p>The page number of the current page returned during paging for a paged query.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The instance ID of the check item.</p>
     * 
     * <strong>example:</strong>
     * <p>i-uf64w4q6p9jti5gl****</p>
     */
    @NameInMap("InstanceIdKey")
    public String instanceIdKey;

    /**
     * <p>The instance ID set of the cloud services to query.</p>
     */
    @NameInMap("InstanceIds")
    public java.util.List<String> instanceIds;

    /**
     * <p>The name of the instance for the check item.</p>
     * 
     * <strong>example:</strong>
     * <p>i-uf64w4q6p9jti5gl****</p>
     */
    @NameInMap("InstanceNameKey")
    public String instanceNameKey;

    /**
     * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The maximum number of entries to return on each page during paging for a paged query. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The region ID of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-qingdao</p>
     */
    @NameInMap("RegionIdKey")
    public String regionIdKey;

    /**
     * <p>The ID of the member accounts in the folder of the resource directory. A member account is an Alibaba Cloud account. You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The sort types of the check items.</p>
     */
    @NameInMap("SortTypes")
    public java.util.List<String> sortTypes;

    /**
     * <p>The statuses of the check items.</p>
     */
    @NameInMap("Statuses")
    public java.util.List<String> statuses;

    public static ListCheckInstanceResultRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCheckInstanceResultRequest self = new ListCheckInstanceResultRequest();
        return TeaModel.build(map, self);
    }

    public ListCheckInstanceResultRequest setCheckId(Long checkId) {
        this.checkId = checkId;
        return this;
    }
    public Long getCheckId() {
        return this.checkId;
    }

    public ListCheckInstanceResultRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListCheckInstanceResultRequest setInstanceIdKey(String instanceIdKey) {
        this.instanceIdKey = instanceIdKey;
        return this;
    }
    public String getInstanceIdKey() {
        return this.instanceIdKey;
    }

    public ListCheckInstanceResultRequest setInstanceIds(java.util.List<String> instanceIds) {
        this.instanceIds = instanceIds;
        return this;
    }
    public java.util.List<String> getInstanceIds() {
        return this.instanceIds;
    }

    public ListCheckInstanceResultRequest setInstanceNameKey(String instanceNameKey) {
        this.instanceNameKey = instanceNameKey;
        return this;
    }
    public String getInstanceNameKey() {
        return this.instanceNameKey;
    }

    public ListCheckInstanceResultRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListCheckInstanceResultRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListCheckInstanceResultRequest setRegionIdKey(String regionIdKey) {
        this.regionIdKey = regionIdKey;
        return this;
    }
    public String getRegionIdKey() {
        return this.regionIdKey;
    }

    public ListCheckInstanceResultRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ListCheckInstanceResultRequest setSortTypes(java.util.List<String> sortTypes) {
        this.sortTypes = sortTypes;
        return this;
    }
    public java.util.List<String> getSortTypes() {
        return this.sortTypes;
    }

    public ListCheckInstanceResultRequest setStatuses(java.util.List<String> statuses) {
        this.statuses = statuses;
        return this;
    }
    public java.util.List<String> getStatuses() {
        return this.statuses;
    }

}
