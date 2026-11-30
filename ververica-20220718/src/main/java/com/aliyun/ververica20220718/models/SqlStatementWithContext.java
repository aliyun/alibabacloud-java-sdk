// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class SqlStatementWithContext extends TeaModel {
    /**
     * <p>The additional dependencies.</p>
     */
    @NameInMap("additionalDependencies")
    public java.util.List<String> additionalDependencies;

    /**
     * <p>Specifies whether the job is a batch job.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("batchMode")
    public Boolean batchMode;

    /**
     * <p>The Flink configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;execution.checkpointing.interval&quot;:&quot;180s&quot;}</p>
     */
    @NameInMap("flinkConfiguration")
    public java.util.Map<String, ?> flinkConfiguration;

    /**
     * <p>The code content.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CREATE TEMPORARY TABLE datagen_source (
     *     name VARCHAR,
     *     score BIGINT
     * ) WITH (
     *    &quot;connector&quot; = &quot;datagen&quot;
     * );</p>
     */
    @NameInMap("statement")
    public String statement;

    /**
     * <p>The DPI engine version.</p>
     * 
     * <strong>example:</strong>
     * <p>vvr-8.0.6-flink-1.17</p>
     */
    @NameInMap("versionName")
    public String versionName;

    public static SqlStatementWithContext build(java.util.Map<String, ?> map) throws Exception {
        SqlStatementWithContext self = new SqlStatementWithContext();
        return TeaModel.build(map, self);
    }

    public SqlStatementWithContext setAdditionalDependencies(java.util.List<String> additionalDependencies) {
        this.additionalDependencies = additionalDependencies;
        return this;
    }
    public java.util.List<String> getAdditionalDependencies() {
        return this.additionalDependencies;
    }

    public SqlStatementWithContext setBatchMode(Boolean batchMode) {
        this.batchMode = batchMode;
        return this;
    }
    public Boolean getBatchMode() {
        return this.batchMode;
    }

    public SqlStatementWithContext setFlinkConfiguration(java.util.Map<String, ?> flinkConfiguration) {
        this.flinkConfiguration = flinkConfiguration;
        return this;
    }
    public java.util.Map<String, ?> getFlinkConfiguration() {
        return this.flinkConfiguration;
    }

    public SqlStatementWithContext setStatement(String statement) {
        this.statement = statement;
        return this;
    }
    public String getStatement() {
        return this.statement;
    }

    public SqlStatementWithContext setVersionName(String versionName) {
        this.versionName = versionName;
        return this;
    }
    public String getVersionName() {
        return this.versionName;
    }

}
