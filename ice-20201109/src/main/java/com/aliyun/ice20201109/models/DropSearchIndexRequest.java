// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class DropSearchIndexRequest extends TeaModel {
    /**
     * <p>The type of the index. Valid values:</p>
     * <ul>
     * <li>mm: large model.</li>
     * <li>face: face.</li>
     * <li>aiLabel: smart tag.</li>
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
     * <li>If you do not specify the search library name, the search index is created in the default search library of Intelligent Media Services (IMS) by default. Default value: ims-default-search-lib.</li>
     * <li>You can also call the <a href="https://help.aliyun.com/document_detail/2584455.html">QuerySearchLib</a> operation to query existing search libraries.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>test1</p>
     */
    @NameInMap("SearchLibName")
    public String searchLibName;

    public static DropSearchIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        DropSearchIndexRequest self = new DropSearchIndexRequest();
        return TeaModel.build(map, self);
    }

    public DropSearchIndexRequest setIndexType(String indexType) {
        this.indexType = indexType;
        return this;
    }
    public String getIndexType() {
        return this.indexType;
    }

    public DropSearchIndexRequest setSearchLibName(String searchLibName) {
        this.searchLibName = searchLibName;
        return this;
    }
    public String getSearchLibName() {
        return this.searchLibName;
    }

}
