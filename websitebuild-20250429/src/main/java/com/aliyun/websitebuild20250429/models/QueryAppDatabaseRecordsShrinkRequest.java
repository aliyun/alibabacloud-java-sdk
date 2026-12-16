// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class QueryAppDatabaseRecordsShrinkRequest extends TeaModel {
    @NameInMap("BizId")
    public String bizId;

    @NameInMap("Cursor")
    public String cursorShrink;

    @NameInMap("Filters")
    public String filtersShrink;

    @NameInMap("Include")
    public String includeShrink;

    @NameInMap("IncludeDeleted")
    public Boolean includeDeleted;

    @NameInMap("IncludeDeletedChildren")
    public Boolean includeDeletedChildren;

    @NameInMap("NeedTotal")
    public Boolean needTotal;

    @NameInMap("OrderBy")
    public String orderByShrink;

    @NameInMap("Page")
    public Integer page;

    @NameInMap("PageSize")
    public Integer pageSize;

    @NameInMap("PaginationMode")
    public String paginationMode;

    @NameInMap("Select")
    public String selectShrink;

    @NameInMap("Table")
    public String table;

    public static QueryAppDatabaseRecordsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryAppDatabaseRecordsShrinkRequest self = new QueryAppDatabaseRecordsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public QueryAppDatabaseRecordsShrinkRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public QueryAppDatabaseRecordsShrinkRequest setCursorShrink(String cursorShrink) {
        this.cursorShrink = cursorShrink;
        return this;
    }
    public String getCursorShrink() {
        return this.cursorShrink;
    }

    public QueryAppDatabaseRecordsShrinkRequest setFiltersShrink(String filtersShrink) {
        this.filtersShrink = filtersShrink;
        return this;
    }
    public String getFiltersShrink() {
        return this.filtersShrink;
    }

    public QueryAppDatabaseRecordsShrinkRequest setIncludeShrink(String includeShrink) {
        this.includeShrink = includeShrink;
        return this;
    }
    public String getIncludeShrink() {
        return this.includeShrink;
    }

    public QueryAppDatabaseRecordsShrinkRequest setIncludeDeleted(Boolean includeDeleted) {
        this.includeDeleted = includeDeleted;
        return this;
    }
    public Boolean getIncludeDeleted() {
        return this.includeDeleted;
    }

    public QueryAppDatabaseRecordsShrinkRequest setIncludeDeletedChildren(Boolean includeDeletedChildren) {
        this.includeDeletedChildren = includeDeletedChildren;
        return this;
    }
    public Boolean getIncludeDeletedChildren() {
        return this.includeDeletedChildren;
    }

    public QueryAppDatabaseRecordsShrinkRequest setNeedTotal(Boolean needTotal) {
        this.needTotal = needTotal;
        return this;
    }
    public Boolean getNeedTotal() {
        return this.needTotal;
    }

    public QueryAppDatabaseRecordsShrinkRequest setOrderByShrink(String orderByShrink) {
        this.orderByShrink = orderByShrink;
        return this;
    }
    public String getOrderByShrink() {
        return this.orderByShrink;
    }

    public QueryAppDatabaseRecordsShrinkRequest setPage(Integer page) {
        this.page = page;
        return this;
    }
    public Integer getPage() {
        return this.page;
    }

    public QueryAppDatabaseRecordsShrinkRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public QueryAppDatabaseRecordsShrinkRequest setPaginationMode(String paginationMode) {
        this.paginationMode = paginationMode;
        return this;
    }
    public String getPaginationMode() {
        return this.paginationMode;
    }

    public QueryAppDatabaseRecordsShrinkRequest setSelectShrink(String selectShrink) {
        this.selectShrink = selectShrink;
        return this;
    }
    public String getSelectShrink() {
        return this.selectShrink;
    }

    public QueryAppDatabaseRecordsShrinkRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
