// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class SearchTableAssetKnowledgeRequest extends TeaModel {
    /**
     * <p>The ID of the database. You can call the <a href="https://help.aliyun.com/document_detail/141873.html">ListDatabases</a> operation to obtain the ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1***</p>
     */
    @NameInMap("DbId")
    public Integer dbId;

    /**
     * <p>The pagination offset. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Offset")
    public Integer offset;

    /**
     * <p>The search keyword used for fuzzy matching of knowledge content.</p>
     * 
     * <strong>example:</strong>
     * <p>Order</p>
     */
    @NameInMap("SearchKey")
    public String searchKey;

    /**
     * <p>The filter for the knowledge display type. Valid values include TABLE, COLUMN, SQL, and SEG. If you leave this parameter empty, all types are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>TABLE</p>
     */
    @NameInMap("ShowType")
    public String showType;

    /**
     * <p>The number of entries to return on each page. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("Size")
    public Integer size;

    /**
     * <p>The name of the table.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>order_info</p>
     */
    @NameInMap("TableName")
    public String tableName;

    public static SearchTableAssetKnowledgeRequest build(java.util.Map<String, ?> map) throws Exception {
        SearchTableAssetKnowledgeRequest self = new SearchTableAssetKnowledgeRequest();
        return TeaModel.build(map, self);
    }

    public SearchTableAssetKnowledgeRequest setDbId(Integer dbId) {
        this.dbId = dbId;
        return this;
    }
    public Integer getDbId() {
        return this.dbId;
    }

    public SearchTableAssetKnowledgeRequest setOffset(Integer offset) {
        this.offset = offset;
        return this;
    }
    public Integer getOffset() {
        return this.offset;
    }

    public SearchTableAssetKnowledgeRequest setSearchKey(String searchKey) {
        this.searchKey = searchKey;
        return this;
    }
    public String getSearchKey() {
        return this.searchKey;
    }

    public SearchTableAssetKnowledgeRequest setShowType(String showType) {
        this.showType = showType;
        return this;
    }
    public String getShowType() {
        return this.showType;
    }

    public SearchTableAssetKnowledgeRequest setSize(Integer size) {
        this.size = size;
        return this;
    }
    public Integer getSize() {
        return this.size;
    }

    public SearchTableAssetKnowledgeRequest setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

}
