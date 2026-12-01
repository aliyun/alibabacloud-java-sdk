// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class QuerySearchIndexRequest extends TeaModel {
    /**
     * <p>The index type. Valid values:</p>
     * <ul>
     * <li>mm: Large model.</li>
     * <li>face: Face.</li>
     * <li>aiLabel: Smart tag.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>mm</p>
     */
    @NameInMap("IndexType")
    public String indexType;

    /**
     * <p>The name of the search library.</p>
     * <ul>
     * <li>If you do not specify a search library name, the search index is created in the default search library of IMS by default. Default value: ims-default-search-lib.</li>
     * <li>You can also call the <a href="https://help.aliyun.com/document_detail/2584455.html">QuerySearchLib</a> operation to query existing search libraries.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>test1</p>
     */
    @NameInMap("SearchLibName")
    public String searchLibName;

    public static QuerySearchIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        QuerySearchIndexRequest self = new QuerySearchIndexRequest();
        return TeaModel.build(map, self);
    }

    public QuerySearchIndexRequest setIndexType(String indexType) {
        this.indexType = indexType;
        return this;
    }
    public String getIndexType() {
        return this.indexType;
    }

    public QuerySearchIndexRequest setSearchLibName(String searchLibName) {
        this.searchLibName = searchLibName;
        return this;
    }
    public String getSearchLibName() {
        return this.searchLibName;
    }

}
