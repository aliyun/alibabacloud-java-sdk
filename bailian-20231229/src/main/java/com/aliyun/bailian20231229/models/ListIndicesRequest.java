// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bailian20231229.models;

import com.aliyun.tea.*;

public class ListIndicesRequest extends TeaModel {
    /**
     * <p>The ID of the knowledge base, which is the <code>Data.Id</code> value returned by the CreateIndex operation.</p>
     * 
     * <strong>example:</strong>
     * <p>otoru9xxxx</p>
     */
    @NameInMap("IndexId")
    public String indexId;

    /**
     * <p>The name of the knowledge base. You can search for a knowledge base by name. The name must be 1 to 20 characters in length and can contain Unicode letters, including English letters, Chinese characters, and digits. It can also contain colons (:), underscores (_), periods (.), and hyphens (-).</p>
     * <p>Default value: empty. An empty value indicates that all knowledge bases in the specified workspace are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>idx_status_score</p>
     */
    @NameInMap("IndexName")
    public String indexName;

    /**
     * <p>The page number to query. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public String pageNumber;

    /**
     * <p>The number of knowledge bases to return on each page in a paged query. There is no maximum limit for paging.
     * Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public String pageSize;

    public static ListIndicesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListIndicesRequest self = new ListIndicesRequest();
        return TeaModel.build(map, self);
    }

    public ListIndicesRequest setIndexId(String indexId) {
        this.indexId = indexId;
        return this;
    }
    public String getIndexId() {
        return this.indexId;
    }

    public ListIndicesRequest setIndexName(String indexName) {
        this.indexName = indexName;
        return this;
    }
    public String getIndexName() {
        return this.indexName;
    }

    public ListIndicesRequest setPageNumber(String pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public String getPageNumber() {
        return this.pageNumber;
    }

    public ListIndicesRequest setPageSize(String pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public String getPageSize() {
        return this.pageSize;
    }

}
