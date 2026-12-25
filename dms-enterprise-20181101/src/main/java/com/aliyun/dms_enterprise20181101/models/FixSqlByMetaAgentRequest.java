// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class FixSqlByMetaAgentRequest extends TeaModel {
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
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>unknown column col</p>
     */
    @NameInMap("Error")
    public String error;

    /**
     * <p>The name of the selected model. Only Qwen series models are supported.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen-plus</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>The remarks.</p>
     * 
     * <strong>example:</strong>
     * <p>What is the correct field?</p>
     */
    @NameInMap("Query")
    public String query;

    /**
     * <p>The SQL statement that contains errors.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>select * from table where col = 1</p>
     */
    @NameInMap("Sql")
    public String sql;

    public static FixSqlByMetaAgentRequest build(java.util.Map<String, ?> map) throws Exception {
        FixSqlByMetaAgentRequest self = new FixSqlByMetaAgentRequest();
        return TeaModel.build(map, self);
    }

    public FixSqlByMetaAgentRequest setDbId(String dbId) {
        this.dbId = dbId;
        return this;
    }
    public String getDbId() {
        return this.dbId;
    }

    public FixSqlByMetaAgentRequest setError(String error) {
        this.error = error;
        return this;
    }
    public String getError() {
        return this.error;
    }

    public FixSqlByMetaAgentRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public FixSqlByMetaAgentRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public FixSqlByMetaAgentRequest setSql(String sql) {
        this.sql = sql;
        return this;
    }
    public String getSql() {
        return this.sql;
    }

}
