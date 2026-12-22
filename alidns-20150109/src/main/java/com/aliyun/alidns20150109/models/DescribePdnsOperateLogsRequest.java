// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribePdnsOperateLogsRequest extends TeaModel {
    /**
     * <p>The operation type. Valid values: ADD, UPDATE, and DELETE.</p>
     * 
     * <strong>example:</strong>
     * <p>ADD</p>
     */
    @NameInMap("ActionType")
    public String actionType;

    /**
     * <p>The end date for the query. Format: YYYY-MM-DD.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-07-01</p>
     */
    @NameInMap("EndDate")
    public String endDate;

    /**
     * <p>The keyword used to filter operations by content.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Keyword")
    public String keyword;

    /**
     * <p>Specifies the language for the request and response. Valid values: zh for Chinese and en for English. Default value: zh.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The page number. Pages start from 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries to return on each page in a paging query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    /**
     * <p>The resource type. Valid values: HTTPDNS and UDP.</p>
     * 
     * <strong>example:</strong>
     * <p>HTTPDNS</p>
     */
    @NameInMap("ResourceType")
    public String resourceType;

    /**
     * <p>The start date for the query. Format: YYYY-MM-DD.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-06-14</p>
     */
    @NameInMap("StartDate")
    public String startDate;

    public static DescribePdnsOperateLogsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribePdnsOperateLogsRequest self = new DescribePdnsOperateLogsRequest();
        return TeaModel.build(map, self);
    }

    public DescribePdnsOperateLogsRequest setActionType(String actionType) {
        this.actionType = actionType;
        return this;
    }
    public String getActionType() {
        return this.actionType;
    }

    public DescribePdnsOperateLogsRequest setEndDate(String endDate) {
        this.endDate = endDate;
        return this;
    }
    public String getEndDate() {
        return this.endDate;
    }

    public DescribePdnsOperateLogsRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public DescribePdnsOperateLogsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribePdnsOperateLogsRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribePdnsOperateLogsRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public DescribePdnsOperateLogsRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

    public DescribePdnsOperateLogsRequest setStartDate(String startDate) {
        this.startDate = startDate;
        return this;
    }
    public String getStartDate() {
        return this.startDate;
    }

}
