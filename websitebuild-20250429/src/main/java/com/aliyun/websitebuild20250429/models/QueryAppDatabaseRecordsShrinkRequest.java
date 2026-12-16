// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class QueryAppDatabaseRecordsShrinkRequest extends TeaModel {
    /**
     * <p>The business ID of the target site. Use a site that the current account has permissions to manage and that has initialized the standard CMS.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261215090000000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>The starting point for cursor-based pagination. Do not pass this parameter for the first query. For subsequent queries, pass the NextCursor value from the previous page as is, retaining six decimal places for the UTC time.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;UpdatedAt&quot;:&quot;2026-12-15T08:30:20.123456Z&quot;,&quot;Id&quot;:&quot;c45ac3e8-e885-4b8f-91c9-b5b9a3103c21&quot;}</p>
     */
    @NameInMap("Cursor")
    public String cursorShrink;

    /**
     * <p>The list of filter conditions. Each condition specifies a field (Field), an operator (Op), and a comparison value (Value).</p>
     */
    @NameInMap("Filters")
    public String filtersShrink;

    /**
     * <p>The associated data to return simultaneously. For products, you can expand product_skus and product_category_links.</p>
     */
    @NameInMap("Include")
    public String includeShrink;

    /**
     * <p>Specifies whether to include soft-deleted primary records. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IncludeDeleted")
    public Boolean includeDeleted;

    /**
     * <p>Specifies whether to include soft-deleted child records when expanding associated data. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IncludeDeletedChildren")
    public Boolean includeDeletedChildren;

    /**
     * <p>Specifies whether to count the total number of records that meet the conditions. Standard pagination counts the total by default, while cursor-based pagination does not.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("NeedTotal")
    public Boolean needTotal;

    /**
     * <p>The sorting rules for standard paging. The Direction parameter can be set to asc or desc. Cursor-based paging is fixed in ascending order by update time and primary key.</p>
     */
    @NameInMap("OrderBy")
    public String orderByShrink;

    /**
     * <p>The page number for standard pagination. Pages start from 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Page")
    public Integer page;

    /**
     * <p>The number of records per page. Default value: 20. Standard pagination supports up to 200 records per page, and cursor-based pagination supports up to 500 records per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The pagination mode. offset queries by page number, and cursor queries by cursor. Default value: offset.</p>
     * 
     * <strong>example:</strong>
     * <p>offset</p>
     */
    @NameInMap("PaginationMode")
    public String paginationMode;

    /**
     * <p>The list of field names to return. When synchronizing records with versions, we recommend including id, revision, and updated_at.</p>
     */
    @NameInMap("Select")
    public String selectShrink;

    /**
     * <p>The name of the site content table. Use lowercase table names. The available options depend on the operation. For example, products represents commodities.</p>
     * 
     * <strong>example:</strong>
     * <p>products</p>
     */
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
