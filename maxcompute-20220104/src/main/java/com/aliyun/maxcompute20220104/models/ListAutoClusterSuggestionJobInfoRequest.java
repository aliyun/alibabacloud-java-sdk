// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoClusterSuggestionJobInfoRequest extends TeaModel {
    /**
     * <p>The date of the analysis batch in the yyyyMMdd format. If this parameter is not specified, the latest batch of the corresponding dataset is used.</p>
     * 
     * <strong>example:</strong>
     * <p>20251123</p>
     */
    @NameInMap("date")
    public String date;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries per page. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The name of the schema to which the table belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>sales</p>
     */
    @NameInMap("schema")
    public String schema;

    public static ListAutoClusterSuggestionJobInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAutoClusterSuggestionJobInfoRequest self = new ListAutoClusterSuggestionJobInfoRequest();
        return TeaModel.build(map, self);
    }

    public ListAutoClusterSuggestionJobInfoRequest setDate(String date) {
        this.date = date;
        return this;
    }
    public String getDate() {
        return this.date;
    }

    public ListAutoClusterSuggestionJobInfoRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListAutoClusterSuggestionJobInfoRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListAutoClusterSuggestionJobInfoRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

}
