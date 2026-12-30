// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class ExecuteSparkWarehouseBatchSQLRequest extends TeaModel {
    /**
     * <p>The client type specified by the customer for the submission. It can be any valid English string, such as Aliyun Dataworks.</p>
     * 
     * <strong>example:</strong>
     * <p>Dataworks。</p>
     */
    @NameInMap("Agency")
    public String agency;

    /**
     * <p>The cluster ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>amv-bp11q28kvl688****</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The maximum amount of sampled data to be written to OSS. Unit: MB. Default value: 4096. Because the size of compressed files is difficult to estimate accurately, the actual amount of data written to OSS will be less than the configured value.</p>
     * 
     * <strong>example:</strong>
     * <p>4096</p>
     */
    @NameInMap("ExecuteResultLimit")
    public Long executeResultLimit;

    /**
     * <p>The maximum allowed execution duration. Unit: seconds. If a batch of SQL statements fails to be executed successfully for a long time after submission, it is marked as a timeout failure. Default value: 360000, which is equivalent to 100 hours.</p>
     * 
     * <strong>example:</strong>
     * <p>3600000</p>
     */
    @NameInMap("ExecuteTimeLimitInSeconds")
    public Long executeTimeLimitInSeconds;

    /**
     * <p>The SQL statements to be executed in batches. Separate multiple SQL statements with semicolons (;). The execution engine executes these SQL statements sequentially in the same session.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CREATE TABLE user(id INT, name STRING);
     * INSERT INTO t VALUE(1, &quot;Bob&quot;);
     * SELECT * FROM t;</p>
     */
    @NameInMap("Query")
    public String query;

    /**
     * <p>The resource group name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("ResourceGroupName")
    public String resourceGroupName;

    /**
     * <p>The additional runtime parameters for SQL execution. The input must be a JSON string.</p>
     * <p>You can specify all runtime SQL configurations documented in the official Apache Spark documentation.</p>
     * <p>This parameter also includes control parameters for the current API to control the behavior of writing data to OSS. The descriptions are as follows:</p>
     * <p>‒ <code>spark.adb.sqlOutputFormat</code>: the file format of the data written to OSS. Default value: <code>CSV</code>. Valid values: <code>CSV</code> and <code>JSON</code>.</p>
     * <p>‒ <code>spark.adb.sqlOutputPartitions</code>: the number of partitions for the SQL results written to OSS. Default value: 1.</p>
     * <p>‒ <code>spark.adb.sqlOutputLocation</code>: the OSS path to which the data is written. The sampled SQL execution results are written to this path. If this parameter is left empty, the sampled SQL execution results are not written to OSS.</p>
     * <p>‒ <code>spark.adb.sqlIgnorePersistError</code>: specifies whether to ignore errors that occur when writing sampled results. Default value: <code>false</code>. If this parameter is set to <code>true</code>, the execution process is not interrupted when the SQL statement is executed successfully but the sampled results fail to be written to OSS.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *  &quot;OSSURL&quot;: &quot;oss://testBucketname/&quot;
     * }</p>
     */
    @NameInMap("RuntimeConfig")
    public String runtimeConfig;

    /**
     * <p>The database name.</p>
     * 
     * <strong>example:</strong>
     * <p>adb_demo</p>
     */
    @NameInMap("Schema")
    public String schema;

    public static ExecuteSparkWarehouseBatchSQLRequest build(java.util.Map<String, ?> map) throws Exception {
        ExecuteSparkWarehouseBatchSQLRequest self = new ExecuteSparkWarehouseBatchSQLRequest();
        return TeaModel.build(map, self);
    }

    public ExecuteSparkWarehouseBatchSQLRequest setAgency(String agency) {
        this.agency = agency;
        return this;
    }
    public String getAgency() {
        return this.agency;
    }

    public ExecuteSparkWarehouseBatchSQLRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public ExecuteSparkWarehouseBatchSQLRequest setExecuteResultLimit(Long executeResultLimit) {
        this.executeResultLimit = executeResultLimit;
        return this;
    }
    public Long getExecuteResultLimit() {
        return this.executeResultLimit;
    }

    public ExecuteSparkWarehouseBatchSQLRequest setExecuteTimeLimitInSeconds(Long executeTimeLimitInSeconds) {
        this.executeTimeLimitInSeconds = executeTimeLimitInSeconds;
        return this;
    }
    public Long getExecuteTimeLimitInSeconds() {
        return this.executeTimeLimitInSeconds;
    }

    public ExecuteSparkWarehouseBatchSQLRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public ExecuteSparkWarehouseBatchSQLRequest setResourceGroupName(String resourceGroupName) {
        this.resourceGroupName = resourceGroupName;
        return this;
    }
    public String getResourceGroupName() {
        return this.resourceGroupName;
    }

    public ExecuteSparkWarehouseBatchSQLRequest setRuntimeConfig(String runtimeConfig) {
        this.runtimeConfig = runtimeConfig;
        return this;
    }
    public String getRuntimeConfig() {
        return this.runtimeConfig;
    }

    public ExecuteSparkWarehouseBatchSQLRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

}
