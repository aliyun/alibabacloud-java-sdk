// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class QueryAppDatabaseRecordsRequest extends TeaModel {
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
    public java.util.Map<String, ?> cursor;

    /**
     * <p>The list of filter conditions. Each condition specifies a field (Field), an operator (Op), and a comparison value (Value).</p>
     */
    @NameInMap("Filters")
    public java.util.List<java.util.Map<String, ?>> filters;

    /**
     * <p>The associated data to return simultaneously. For products, you can expand product_skus and product_category_links.</p>
     */
    @NameInMap("Include")
    public java.util.List<String> include;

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
    public java.util.List<java.util.Map<String, ?>> orderBy;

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
    public java.util.List<String> select;

    /**
     * <p>The name of the site content table. Use lowercase table names. The available options depend on the operation. For example, products represents commodities.</p>
     * 
     * <strong>example:</strong>
     * <p>products</p>
     */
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
