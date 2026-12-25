// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class AssetAnswerSSERequest extends TeaModel {
    /**
     * <p>The database ID. This parameter is optional. If you specify this parameter, the Q&amp;A is performed within the specified database. If you do not specify this parameter, tenant-level cross-database global Q&amp;A is performed. You can call the <a href="https://help.aliyun.com/document_detail/141873.html">ListDatabases</a> operation to obtain the database ID.</p>
     * 
     * <strong>example:</strong>
     * <p>78459741</p>
     */
    @NameInMap("DbId")
    public String dbId;

    /**
     * <p>The name of the selected model. Only Qwen series models are supported.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen-max</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>The natural language question from the user.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Find the user table</p>
     */
    @NameInMap("Query")
    public String query;

    /**
     * <p>The request ID for the current Q&amp;A round. This ID is used in the requestId field of SSE events.</p>
     * 
     * <strong>example:</strong>
     * <p>test_001</p>
     */
    @NameInMap("QueryId")
    public String queryId;

    /**
     * <p>The session ID. This ID is used to associate the context of multi-turn conversations.</p>
     * 
     * <strong>example:</strong>
     * <p>48363552-225c-4c93-aeab-ea9b9d064b96</p>
     */
    @NameInMap("SessionId")
    public String sessionId;

    public static AssetAnswerSSERequest build(java.util.Map<String, ?> map) throws Exception {
        AssetAnswerSSERequest self = new AssetAnswerSSERequest();
        return TeaModel.build(map, self);
    }

    public AssetAnswerSSERequest setDbId(String dbId) {
        this.dbId = dbId;
        return this;
    }
    public String getDbId() {
        return this.dbId;
    }

    public AssetAnswerSSERequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public AssetAnswerSSERequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public AssetAnswerSSERequest setQueryId(String queryId) {
        this.queryId = queryId;
        return this;
    }
    public String getQueryId() {
        return this.queryId;
    }

    public AssetAnswerSSERequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

}
