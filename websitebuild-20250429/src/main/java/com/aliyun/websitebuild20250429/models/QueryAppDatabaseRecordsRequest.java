// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class QueryAppDatabaseRecordsRequest extends TeaModel {
    @NameInMap("BizId")
    public String bizId;

    @NameInMap("Cursor")
    public java.util.Map<String, ?> cursor;

    @NameInMap("Filters")
    public java.util.List<java.util.Map<String, ?>> filters;

    @NameInMap("Include")
    public java.util.List<String> include;

    @NameInMap("IncludeDeleted")
    public Boolean includeDeleted;

    @NameInMap("IncludeDeletedChildren")
    public Boolean includeDeletedChildren;

    @NameInMap("NeedTotal")
    public Boolean needTotal;

    @NameInMap("OrderBy")
    public java.util.List<java.util.Map<String, ?>> orderBy;

    @NameInMap("Page")
    public Integer page;

    @NameInMap("PageSize")
    public Integer pageSize;

    @NameInMap("PaginationMode")
    public String paginationMode;

    @NameInMap("Select")
    public java.util.List<String> select;

    @NameInMap("Table")
    public String table;

    public static QueryAppDatabaseRecordsRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryAppDatabaseRecordsRequest self = new QueryAppDatabaseRecordsRequest();
        return TeaModel.build(map, self);
    }

    public QueryAppDatabaseRecordsRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public QueryAppDatabaseRecordsRequest setCursor(java.util.Map<String, ?> cursor) {
        this.cursor = cursor;
        return this;
    }
    public java.util.Map<String, ?> getCursor() {
        return this.cursor;
    }

    public QueryAppDatabaseRecordsRequest setFilters(java.util.List<java.util.Map<String, ?>> filters) {
        this.filters = filters;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getFilters() {
        return this.filters;
    }

    public QueryAppDatabaseRecordsRequest setInclude(java.util.List<String> include) {
        this.include = include;
        return this;
    }
    public java.util.List<String> getInclude() {
        return this.include;
    }

    public QueryAppDatabaseRecordsRequest setIncludeDeleted(Boolean includeDeleted) {
        this.includeDeleted = includeDeleted;
        return this;
    }
    public Boolean getIncludeDeleted() {
        return this.includeDeleted;
    }

    public QueryAppDatabaseRecordsRequest setIncludeDeletedChildren(Boolean includeDeletedChildren) {
        this.includeDeletedChildren = includeDeletedChildren;
        return this;
    }
    public Boolean getIncludeDeletedChildren() {
        return this.includeDeletedChildren;
    }

    public QueryAppDatabaseRecordsRequest setNeedTotal(Boolean needTotal) {
        this.needTotal = needTotal;
        return this;
    }
    public Boolean getNeedTotal() {
        return this.needTotal;
    }

    public QueryAppDatabaseRecordsRequest setOrderBy(java.util.List<java.util.Map<String, ?>> orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getOrderBy() {
        return this.orderBy;
    }

    public QueryAppDatabaseRecordsRequest setPage(Integer page) {
        this.page = page;
        return this;
    }
    public Integer getPage() {
        return this.page;
    }

    public QueryAppDatabaseRecordsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public QueryAppDatabaseRecordsRequest setPaginationMode(String paginationMode) {
        this.paginationMode = paginationMode;
        return this;
    }
    public String getPaginationMode() {
        return this.paginationMode;
    }

    public QueryAppDatabaseRecordsRequest setSelect(java.util.List<String> select) {
        this.select = select;
        return this;
    }
    public java.util.List<String> getSelect() {
        return this.select;
    }

    public QueryAppDatabaseRecordsRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
