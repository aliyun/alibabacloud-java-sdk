// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class SqlExecution extends TeaModel {
    /**
     * <p>Specifies whether the batch mode is used.</p>
     */
    @NameInMap("batchMode")
    public Boolean batchMode;

    /**
     * <p>The description.</p>
     * 
     * <strong>example:</strong>
     * <p>Order data query</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The error or status message.</p>
     * 
     * <strong>example:</strong>
     * <p>SQL execution failed</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The name.</p>
     * 
     * <strong>example:</strong>
     * <p>sql-query-1</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The namespace.</p>
     * 
     * <strong>example:</strong>
     * <p>default-namespace</p>
     */
    @NameInMap("namespace")
    public String namespace;

    /**
     * <p>The session cluster name.</p>
     * 
     * <strong>example:</strong>
     * <p>test-session</p>
     */
    @NameInMap("sessionClusterName")
    public String sessionClusterName;

    /**
     * <p>The SQL execution ID.</p>
     * 
     * <strong>example:</strong>
     * <p>exec-sql-20250405abc</p>
     */
    @NameInMap("sqlExecutionId")
    public String sqlExecutionId;

    /**
     * <p>The associated SQL file ID.</p>
     * 
     * <strong>example:</strong>
     * <p>sql-f-abc123xyz</p>
     */
    @NameInMap("sqlFileId")
    public String sqlFileId;

    /**
     * <p>The SQL script content.</p>
     * 
     * <strong>example:</strong>
     * <p>SELECT * FROM orders;</p>
     */
    @NameInMap("sqlScript")
    public String sqlScript;

    /**
     * <p>The execution status.</p>
     * 
     * <strong>example:</strong>
     * <p>FINISHED</p>
     */
    @NameInMap("state")
    public String state;

    /**
     * <p>The execution information of each statement in the SQL script.</p>
     */
    @NameInMap("statements")
    public java.util.List<SqlStatement> statements;

    /**
     * <p>The workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>edcef******b4f</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static SqlExecution build(java.util.Map<String, ?> map) throws Exception {
        SqlExecution self = new SqlExecution();
        return TeaModel.build(map, self);
    }

    public SqlExecution setBatchMode(Boolean batchMode) {
        this.batchMode = batchMode;
        return this;
    }
    public Boolean getBatchMode() {
        return this.batchMode;
    }

    public SqlExecution setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public SqlExecution setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public SqlExecution setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public SqlExecution setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public SqlExecution setSessionClusterName(String sessionClusterName) {
        this.sessionClusterName = sessionClusterName;
        return this;
    }
    public String getSessionClusterName() {
        return this.sessionClusterName;
    }

    public SqlExecution setSqlExecutionId(String sqlExecutionId) {
        this.sqlExecutionId = sqlExecutionId;
        return this;
    }
    public String getSqlExecutionId() {
        return this.sqlExecutionId;
    }

    public SqlExecution setSqlFileId(String sqlFileId) {
        this.sqlFileId = sqlFileId;
        return this;
    }
    public String getSqlFileId() {
        return this.sqlFileId;
    }

    public SqlExecution setSqlScript(String sqlScript) {
        this.sqlScript = sqlScript;
        return this;
    }
    public String getSqlScript() {
        return this.sqlScript;
    }

    public SqlExecution setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public SqlExecution setStatements(java.util.List<SqlStatement> statements) {
        this.statements = statements;
        return this;
    }
    public java.util.List<SqlStatement> getStatements() {
        return this.statements;
    }

    public SqlExecution setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
