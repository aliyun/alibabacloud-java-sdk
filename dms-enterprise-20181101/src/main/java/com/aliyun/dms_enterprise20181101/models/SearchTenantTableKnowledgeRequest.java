// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class SearchTenantTableKnowledgeRequest extends TeaModel {
    /**
     * <p>The database ID. This parameter is optional. If you specify this parameter, the system searches for tables within the specified database. If you do not specify this parameter, the system searches for tables across databases at the tenant level.</p>
     * 
     * <strong>example:</strong>
     * <p>78459741</p>
     */
    @NameInMap("DbId")
    public String dbId;

    /**
     * <p>The maximum number of table knowledge entries to return. Default value: 20. Maximum value: 50.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("Limit")
    public Integer limit;

    /**
     * <p>The name of the selected model. Only Qwen series models are supported.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen-plus</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>The description for searching tables by using natural language.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Help me find tables related to user orders</p>
     */
    @NameInMap("Query")
    public String query;

    /**
     * <p>The session ID. This parameter is optional.</p>
     * 
     * <strong>example:</strong>
     * <p>48363552-225c-4c93-aeab-ea9b9d064b96</p>
     */
    @NameInMap("SessionId")
    public String sessionId;

    public static SearchTenantTableKnowledgeRequest build(java.util.Map<String, ?> map) throws Exception {
        SearchTenantTableKnowledgeRequest self = new SearchTenantTableKnowledgeRequest();
        return TeaModel.build(map, self);
    }

    public SearchTenantTableKnowledgeRequest setDbId(String dbId) {
        this.dbId = dbId;
        return this;
    }
    public String getDbId() {
        return this.dbId;
    }

    public SearchTenantTableKnowledgeRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public SearchTenantTableKnowledgeRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public SearchTenantTableKnowledgeRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public SearchTenantTableKnowledgeRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

}
