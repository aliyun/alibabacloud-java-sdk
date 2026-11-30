// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class StartSqlExecutionBody extends TeaModel {
    /**
     * <p>The execution description.</p>
     * 
     * <strong>example:</strong>
     * <p>Order data query</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The ID of the associated query script. This is a required parameter that provides execution environment configurations, such as Session Cluster and Flink configurations, and serves as the parentResourceId for deduplication.</p>
     * 
     * <strong>example:</strong>
     * <p>sql-f-abc123xyz</p>
     */
    @NameInMap("sqlFileId")
    public String sqlFileId;

    /**
     * <p>The content of the SQL script to execute.</p>
     * 
     * <strong>example:</strong>
     * <p>SELECT * FROM orders;</p>
     */
    @NameInMap("sqlScript")
    public String sqlScript;

    public static StartSqlExecutionBody build(java.util.Map<String, ?> map) throws Exception {
        StartSqlExecutionBody self = new StartSqlExecutionBody();
        return TeaModel.build(map, self);
    }

    public StartSqlExecutionBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public StartSqlExecutionBody setSqlFileId(String sqlFileId) {
        this.sqlFileId = sqlFileId;
        return this;
    }
    public String getSqlFileId() {
        return this.sqlFileId;
    }

    public StartSqlExecutionBody setSqlScript(String sqlScript) {
        this.sqlScript = sqlScript;
        return this;
    }
    public String getSqlScript() {
        return this.sqlScript;
    }

}
