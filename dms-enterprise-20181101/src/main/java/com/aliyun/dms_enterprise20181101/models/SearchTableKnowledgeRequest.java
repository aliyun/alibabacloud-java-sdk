// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class SearchTableKnowledgeRequest extends TeaModel {
    /**
     * <p>The database ID. You can call the <a href="https://help.aliyun.com/document_detail/141873.html">ListDatabases</a> operation to obtain the database ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1***</p>
     */
    @NameInMap("DbId")
    public String dbId;

    /**
     * <p>The name of the selected model. Only Qwen series models are supported.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen-plus</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>The user query information.</p>
     * 
     * <strong>example:</strong>
     * <p>Check the current canary release status</p>
     */
    @NameInMap("Query")
    public String query;

    public static SearchTableKnowledgeRequest build(java.util.Map<String, ?> map) throws Exception {
        SearchTableKnowledgeRequest self = new SearchTableKnowledgeRequest();
        return TeaModel.build(map, self);
    }

    public SearchTableKnowledgeRequest setDbId(String dbId) {
        this.dbId = dbId;
        return this;
    }
    public String getDbId() {
        return this.dbId;
    }

    public SearchTableKnowledgeRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public SearchTableKnowledgeRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

}
