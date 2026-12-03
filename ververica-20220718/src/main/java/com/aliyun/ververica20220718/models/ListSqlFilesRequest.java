// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class ListSqlFilesRequest extends TeaModel {
    /**
     * <p>The name of the query script for fuzzy matching.</p>
     * 
     * <strong>example:</strong>
     * <p>order-analysis</p>
     */
    @NameInMap("fuzzySqlFileName")
    public String fuzzySqlFileName;

    /**
     * <p>The ID of the parent folder.</p>
     * 
     * <strong>example:</strong>
     * <p>f47ac10b-58cc-xxxx-xxxx-xxxxxxxxxxxx</p>
     */
    @NameInMap("parentId")
    public String parentId;

    public static ListSqlFilesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSqlFilesRequest self = new ListSqlFilesRequest();
        return TeaModel.build(map, self);
    }

    public ListSqlFilesRequest setFuzzySqlFileName(String fuzzySqlFileName) {
        this.fuzzySqlFileName = fuzzySqlFileName;
        return this;
    }
    public String getFuzzySqlFileName() {
        return this.fuzzySqlFileName;
    }

    public ListSqlFilesRequest setParentId(String parentId) {
        this.parentId = parentId;
        return this;
    }
    public String getParentId() {
        return this.parentId;
    }

}
