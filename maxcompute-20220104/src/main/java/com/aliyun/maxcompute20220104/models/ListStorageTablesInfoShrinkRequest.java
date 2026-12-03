// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListStorageTablesInfoShrinkRequest extends TeaModel {
    /**
     * <p>Specifies whether to sort the results in ascending order when orderColumn is specified. A value of true indicates ascending order, and a value of false indicates descending order. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ascOrder")
    public Boolean ascOrder;

    /**
     * <p>The statistical snapshot date. The format is yyyyMMdd. The date must be earlier than the current day.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20251125</p>
     */
    @NameInMap("date")
    public String date;

    /**
     * <p>The field used for sorting. Valid values: totalStorageFileCount, totalStorage, standardStorageFileCount, standardStorage, longTermStorageFileCount, longTermStorage, lowFreqStorageFileCount, lowFreqStorage, totalFrequency, and totalInputAmount. If this parameter is not specified, no sorting is applied.</p>
     * 
     * <strong>example:</strong>
     * <p>totalStorage</p>
     */
    @NameInMap("orderColumn")
    public String orderColumn;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries per page. Default value: 10. Maximum value: 100. If the value exceeds 100, it is processed as 100.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The number of days to look back for calculating the total storage change rate. The value must be greater than 0. Default value: 1. For example, a value of 7 indicates that the storage usage on the statistical date is compared with the snapshot from 7 days ago.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("recentDays")
    public Integer recentDays;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>The name of the schema to query. If this parameter is not specified, the default schema is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("schema")
    public String schema;

    /**
     * <p>The table name prefix used to filter tables by name. For example, sales matches tables whose names start with sales.</p>
     * 
     * <strong>example:</strong>
     * <p>sales</p>
     */
    @NameInMap("tablePrefix")
    public String tablePrefix;

    /**
     * <p>The tenant ID. You can view the tenant ID by logging on to the MaxCompute console and choosing <strong>Tenant Management</strong> &gt; <strong>Tenant Properties</strong> in the left-side navigation pane.</p>
     * 
     * <strong>example:</strong>
     * <p>28074710977****</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    /**
     * <p>The storage type filter. Valid values:</p>
     * <ul>
     * <li>standardStorage: standard storage</li>
     * <li>lowFreqStorage: infrequent access storage</li>
     * <li>longTermStorage: long-term storage</li>
     * <li>mixedStorage: mixed storage
     * If this parameter is not specified, tables are not filtered by storage type.</li>
     * </ul>
     */
    @NameInMap("types")
    public String typesShrink;

    public static ListStorageTablesInfoShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListStorageTablesInfoShrinkRequest self = new ListStorageTablesInfoShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListStorageTablesInfoShrinkRequest setAscOrder(Boolean ascOrder) {
        this.ascOrder = ascOrder;
        return this;
    }
    public Boolean getAscOrder() {
        return this.ascOrder;
    }

    public ListStorageTablesInfoShrinkRequest setDate(String date) {
        this.date = date;
        return this;
    }
    public String getDate() {
        return this.date;
    }

    public ListStorageTablesInfoShrinkRequest setOrderColumn(String orderColumn) {
        this.orderColumn = orderColumn;
        return this;
    }
    public String getOrderColumn() {
        return this.orderColumn;
    }

    public ListStorageTablesInfoShrinkRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListStorageTablesInfoShrinkRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListStorageTablesInfoShrinkRequest setRecentDays(Integer recentDays) {
        this.recentDays = recentDays;
        return this;
    }
    public Integer getRecentDays() {
        return this.recentDays;
    }

    public ListStorageTablesInfoShrinkRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public ListStorageTablesInfoShrinkRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

    public ListStorageTablesInfoShrinkRequest setTablePrefix(String tablePrefix) {
        this.tablePrefix = tablePrefix;
        return this;
    }
    public String getTablePrefix() {
        return this.tablePrefix;
    }

    public ListStorageTablesInfoShrinkRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public ListStorageTablesInfoShrinkRequest setTypesShrink(String typesShrink) {
        this.typesShrink = typesShrink;
        return this;
    }
    public String getTypesShrink() {
        return this.typesShrink;
    }

}
