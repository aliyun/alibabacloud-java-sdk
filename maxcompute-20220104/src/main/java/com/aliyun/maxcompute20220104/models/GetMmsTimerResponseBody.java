// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMmsTimerResponseBody extends TeaModel {
    /**
     * <p>The returned data.</p>
     */
    @NameInMap("data")
    public GetMmsTimerResponseBodyData data;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>0a06dfe716674588654372173ec0da</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetMmsTimerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMmsTimerResponseBody self = new GetMmsTimerResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMmsTimerResponseBody setData(GetMmsTimerResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetMmsTimerResponseBodyData getData() {
        return this.data;
    }

    public GetMmsTimerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetMmsTimerResponseBodyDataConfig extends TeaModel {
        /**
         * <p>The mapping of source column names to destination column names.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;c-1&quot;:&quot;c_2&quot;}</p>
         */
        @NameInMap("columnMapping")
        public java.util.Map<String, String> columnMapping;

        /**
         * <p>Specifies whether to migrate table data.</p>
         */
        @NameInMap("enableDataMigration")
        public Boolean enableDataMigration;

        /**
         * <p>Specifies whether to migrate the table schema.</p>
         */
        @NameInMap("enableSchemaMigration")
        public Boolean enableSchemaMigration;

        /**
         * <p>Specifies whether to enable verification. Currently, the verification method is to execute SELECT COUNT on the source and destination to compare the number of rows.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableVerification")
        public Boolean enableVerification;

        /**
         * <p>Other configuration information.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("others")
        public java.util.Map<String, ?> others;

        /**
         * <p>The partition filter expression. This parameter configures the partition filter expression for a specified table.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;student&quot;:&quot;p1 &gt;= &quot;2022-03-04&quot;&quot;}</p>
         */
        @NameInMap("partitionFilters")
        public java.util.Map<String, String> partitionFilters;

        /**
         * <p>When type is set to Partitions, this parameter specifies the list of partition IDs for the tables to be migrated.</p>
         */
        @NameInMap("partitions")
        public java.util.List<Long> partitions;

        /**
         * <p>When type is set to Database, this parameter specifies the tables to be excluded from migration.</p>
         */
        @NameInMap("tableBlackList")
        public java.util.List<String> tableBlackList;

        /**
         * <p>The mapping from the source table name to the destination table name.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;a&quot;:&quot;a1&quot;}</p>
         */
        @NameInMap("tableMapping")
        public java.util.Map<String, String> tableMapping;

        /**
         * <p>When type is set to Database, this parameter specifies the list of tables to be migrated. If tableWhiteList is not specified, all tables in the corresponding database are migrated.</p>
         */
        @NameInMap("tableWhiteList")
        public java.util.List<String> tableWhiteList;

        /**
         * <p>When type is set to Tables, this parameter specifies the list of names of the tables to be migrated.</p>
         */
        @NameInMap("tables")
        public java.util.List<String> tables;

        public static GetMmsTimerResponseBodyDataConfig build(java.util.Map<String, ?> map) throws Exception {
            GetMmsTimerResponseBodyDataConfig self = new GetMmsTimerResponseBodyDataConfig();
            return TeaModel.build(map, self);
        }

        public GetMmsTimerResponseBodyDataConfig setColumnMapping(java.util.Map<String, String> columnMapping) {
            this.columnMapping = columnMapping;
            return this;
        }
        public java.util.Map<String, String> getColumnMapping() {
            return this.columnMapping;
        }

        public GetMmsTimerResponseBodyDataConfig setEnableDataMigration(Boolean enableDataMigration) {
            this.enableDataMigration = enableDataMigration;
            return this;
        }
        public Boolean getEnableDataMigration() {
            return this.enableDataMigration;
        }

        public GetMmsTimerResponseBodyDataConfig setEnableSchemaMigration(Boolean enableSchemaMigration) {
            this.enableSchemaMigration = enableSchemaMigration;
            return this;
        }
        public Boolean getEnableSchemaMigration() {
            return this.enableSchemaMigration;
        }

        public GetMmsTimerResponseBodyDataConfig setEnableVerification(Boolean enableVerification) {
            this.enableVerification = enableVerification;
            return this;
        }
        public Boolean getEnableVerification() {
            return this.enableVerification;
        }

        public GetMmsTimerResponseBodyDataConfig setOthers(java.util.Map<String, ?> others) {
            this.others = others;
            return this;
        }
        public java.util.Map<String, ?> getOthers() {
            return this.others;
        }

        public GetMmsTimerResponseBodyDataConfig setPartitionFilters(java.util.Map<String, String> partitionFilters) {
            this.partitionFilters = partitionFilters;
            return this;
        }
        public java.util.Map<String, String> getPartitionFilters() {
            return this.partitionFilters;
        }

        public GetMmsTimerResponseBodyDataConfig setPartitions(java.util.List<Long> partitions) {
            this.partitions = partitions;
            return this;
        }
        public java.util.List<Long> getPartitions() {
            return this.partitions;
        }

        public GetMmsTimerResponseBodyDataConfig setTableBlackList(java.util.List<String> tableBlackList) {
            this.tableBlackList = tableBlackList;
            return this;
        }
        public java.util.List<String> getTableBlackList() {
            return this.tableBlackList;
        }

        public GetMmsTimerResponseBodyDataConfig setTableMapping(java.util.Map<String, String> tableMapping) {
            this.tableMapping = tableMapping;
            return this;
        }
        public java.util.Map<String, String> getTableMapping() {
            return this.tableMapping;
        }

        public GetMmsTimerResponseBodyDataConfig setTableWhiteList(java.util.List<String> tableWhiteList) {
            this.tableWhiteList = tableWhiteList;
            return this;
        }
        public java.util.List<String> getTableWhiteList() {
            return this.tableWhiteList;
        }

        public GetMmsTimerResponseBodyDataConfig setTables(java.util.List<String> tables) {
            this.tables = tables;
            return this;
        }
        public java.util.List<String> getTables() {
            return this.tables;
        }

    }

    public static class GetMmsTimerResponseBodyData extends TeaModel {
        /**
         * <p>The configuration of the migration job.</p>
         */
        @NameInMap("config")
        public GetMmsTimerResponseBodyDataConfig config;

        /**
         * <p>The time when the task was created.
         * The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1730946421757</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The ID of the source database.</p>
         * 
         * <strong>example:</strong>
         * <p>23</p>
         */
        @NameInMap("dbId")
        public Long dbId;

        /**
         * <p>The ID of the scheduled task.</p>
         * 
         * <strong>example:</strong>
         * <p>2523</p>
         */
        @NameInMap("id")
        public Long id;

        /**
         * <p>The name of the scheduled task.</p>
         * 
         * <strong>example:</strong>
         * <p>sale_detail</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The scheduling type of the scheduled task.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily</p>
         */
        @NameInMap("scheduleType")
        public String scheduleType;

        /**
         * <p>The ID of the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>2000017</p>
         */
        @NameInMap("sourceId")
        public Long sourceId;

        /**
         * <p>The name of the source database.</p>
         * 
         * <strong>example:</strong>
         * <p>mms_test</p>
         */
        @NameInMap("srcDbName")
        public String srcDbName;

        /**
         * <p>Specifies whether the task is stopped.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("stopped")
        public Boolean stopped;

        /**
         * <p>The type of the migration job, which determines the scope of objects to be migrated when the scheduled task is executed.</p>
         * 
         * <strong>example:</strong>
         * <p>Tables</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The latest update time of the scheduled task.
         * The time is displayed in ISO 8601 format in UTC, such as YYYY-MM-DDThh:mm:ssZ.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-01T02:18:01Z</p>
         */
        @NameInMap("updateTime")
        public String updateTime;

        /**
         * <p>The value of the scheduling parameter for the scheduled task. When scheduleType is set to Daily, specify the hour and minute for daily execution in the 24-hour format, such as 09:30. When scheduleType is set to Hourly, specify the minute for hourly execution, with a value ranging from 0 to 59. The matching is performed based on the default time zone of the server JVM.</p>
         * 
         * <strong>example:</strong>
         * <p>09:30</p>
         */
        @NameInMap("value")
        public String value;

        public static GetMmsTimerResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetMmsTimerResponseBodyData self = new GetMmsTimerResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetMmsTimerResponseBodyData setConfig(GetMmsTimerResponseBodyDataConfig config) {
            this.config = config;
            return this;
        }
        public GetMmsTimerResponseBodyDataConfig getConfig() {
            return this.config;
        }

        public GetMmsTimerResponseBodyData setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetMmsTimerResponseBodyData setDbId(Long dbId) {
            this.dbId = dbId;
            return this;
        }
        public Long getDbId() {
            return this.dbId;
        }

        public GetMmsTimerResponseBodyData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetMmsTimerResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetMmsTimerResponseBodyData setScheduleType(String scheduleType) {
            this.scheduleType = scheduleType;
            return this;
        }
        public String getScheduleType() {
            return this.scheduleType;
        }

        public GetMmsTimerResponseBodyData setSourceId(Long sourceId) {
            this.sourceId = sourceId;
            return this;
        }
        public Long getSourceId() {
            return this.sourceId;
        }

        public GetMmsTimerResponseBodyData setSrcDbName(String srcDbName) {
            this.srcDbName = srcDbName;
            return this;
        }
        public String getSrcDbName() {
            return this.srcDbName;
        }

        public GetMmsTimerResponseBodyData setStopped(Boolean stopped) {
            this.stopped = stopped;
            return this;
        }
        public Boolean getStopped() {
            return this.stopped;
        }

        public GetMmsTimerResponseBodyData setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetMmsTimerResponseBodyData setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

        public GetMmsTimerResponseBodyData setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
