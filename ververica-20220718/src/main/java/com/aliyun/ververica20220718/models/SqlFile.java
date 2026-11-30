// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class SqlFile extends TeaModel {
    /**
     * <p>Specifies whether to run the query script in batch mode.</p>
     */
    @NameInMap("batchMode")
    @Deprecated
    public String batchMode;

    /**
     * <p>The description of the query script file.</p>
     * 
     * <strong>example:</strong>
     * <p>Order data query script</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The name of the query script. This field is required when you create a SqlFile.</p>
     * 
     * <strong>example:</strong>
     * <p>orders-query</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The name of the project workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>test-flink-bigdata-default</p>
     */
    @NameInMap("namespace")
    public String namespace;

    /**
     * <p>The ID of the parent folder. This field is required when you create a SqlFile.</p>
     * 
     * <strong>example:</strong>
     * <p>95c0787c-408f-4e1f-88ba-ef0a84a2c2ee</p>
     */
    @NameInMap("parentId")
    public String parentId;

    /**
     * <p>The session cluster used to run the query script. This field is required when you create a SqlFile.</p>
     * 
     * <strong>example:</strong>
     * <p>test-session</p>
     */
    @NameInMap("sessionClusterName")
    public String sessionClusterName;

    /**
     * <p>The unique ID of the query script file.</p>
     * 
     * <strong>example:</strong>
     * <p>sql-f-abc123xyz</p>
     */
    @NameInMap("sqlFileId")
    public String sqlFileId;

    /**
     * <p>The SQL script. This field is required when you create a SqlFile.</p>
     * 
     * <strong>example:</strong>
     * <p>SELECT * FROM orders;</p>
     */
    @NameInMap("sqlScript")
    public String sqlScript;

    /**
     * <p>The workspace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>710d6a64d8****</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static SqlFile build(java.util.Map<String, ?> map) throws Exception {
        SqlFile self = new SqlFile();
        return TeaModel.build(map, self);
    }

    @Deprecated
    public SqlFile setBatchMode(String batchMode) {
        this.batchMode = batchMode;
        return this;
    }
    public String getBatchMode() {
        return this.batchMode;
    }

    public SqlFile setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public SqlFile setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public SqlFile setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public SqlFile setParentId(String parentId) {
        this.parentId = parentId;
        return this;
    }
    public String getParentId() {
        return this.parentId;
    }

    public SqlFile setSessionClusterName(String sessionClusterName) {
        this.sessionClusterName = sessionClusterName;
        return this;
    }
    public String getSessionClusterName() {
        return this.sessionClusterName;
    }

    public SqlFile setSqlFileId(String sqlFileId) {
        this.sqlFileId = sqlFileId;
        return this;
    }
    public String getSqlFileId() {
        return this.sqlFileId;
    }

    public SqlFile setSqlScript(String sqlScript) {
        this.sqlScript = sqlScript;
        return this;
    }
    public String getSqlScript() {
        return this.sqlScript;
    }

    public SqlFile setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
