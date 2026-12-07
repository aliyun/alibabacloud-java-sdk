// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListCrossRegionRepTablesResponseBody extends TeaModel {
    /**
     * <p>The query result, which includes the table replication details on the current page. If matching replication tasks are found, pagination information is also returned.</p>
     */
    @NameInMap("data")
    public ListCrossRegionRepTablesResponseBodyData data;

    /**
     * <p>The error code returned when the request fails. For example, if the page number is less than 1, ILLEGAL_ARGUMENT is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>ILLEGAL_ARGUMENT</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>pageNumber should be bigger than 0</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the request. A value of 200 indicates that the query is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the request. You can provide this value for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListCrossRegionRepTablesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListCrossRegionRepTablesResponseBody self = new ListCrossRegionRepTablesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListCrossRegionRepTablesResponseBody setData(ListCrossRegionRepTablesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListCrossRegionRepTablesResponseBodyData getData() {
        return this.data;
    }

    public ListCrossRegionRepTablesResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListCrossRegionRepTablesResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListCrossRegionRepTablesResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListCrossRegionRepTablesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables extends TeaModel {
        /**
         * <p>The data version time in the backup region. For partitioned tables with partition statistics, the backup version time of the same partition mentioned above is used. The format is yyyy-MM-dd HH:mm:ss, and the time zone is UTC+8.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-03 16:19:30</p>
         */
        @NameInMap("backupDataVersionTime")
        public String backupDataVersionTime;

        /**
         * <p>The number of partitions with identical primary and secondary data versions among the partitions involved in the statistics. This field applies to partitioned tables.</p>
         * 
         * <strong>example:</strong>
         * <p>11</p>
         */
        @NameInMap("consistentPartitionCnt")
        public Integer consistentPartitionCnt;

        /**
         * <p>The difference between the data version time in the primary region and the corresponding backup version time, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>30000</p>
         */
        @NameInMap("delay")
        public Long delay;

        /**
         * <p>Indicates whether the primary and secondary data versions are consistent. For non-partitioned tables, the primary and secondary versions of the table are compared. For partitioned tables, true is returned only when partition statistics are obtained and all partitions involved in the statistics are consistent.</p>
         */
        @NameInMap("isConsistent")
        public Boolean isConsistent;

        /**
         * <p>Indicates whether the table is a partitioned table. Valid values:</p>
         * <ul>
         * <li>true: The table is a partitioned table.</li>
         * <li>false: The table is a non-partitioned table.</li>
         * </ul>
         */
        @NameInMap("isPartitioned")
        public Boolean isPartitioned;

        /**
         * <p>The number of partitions involved in consistency statistics. Only partitions whose data versions can be read on both the primary and secondary sides are counted. This field applies to partitioned tables.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("partitionCnt")
        public Integer partitionCnt;

        /**
         * <p>The data version time in the primary region. For partitioned tables with partition statistics, the latest primary region version time among the partitions involved in the statistics is used. The format is yyyy-MM-dd HH:mm:ss, and the time zone is UTC+8.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-03 16:20:00</p>
         */
        @NameInMap("primaryDataVersionTime")
        public String primaryDataVersionTime;

        /**
         * <p>The name of the MaxCompute project that serves as the replication source.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("projectName")
        public String projectName;

        /**
         * <p>The name of the schema to which the table belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("schemaName")
        public String schemaName;

        /**
         * <p>The table ID. This field is not returned in the current API implementation.</p>
         * 
         * <strong>example:</strong>
         * <p>tableId-xxx</p>
         */
        @NameInMap("tableId")
        public String tableId;

        /**
         * <p>The name of the table.</p>
         * 
         * <strong>example:</strong>
         * <p>sales_detail</p>
         */
        @NameInMap("tableName")
        public String tableName;

        public static ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables build(java.util.Map<String, ?> map) throws Exception {
            ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables self = new ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables();
            return TeaModel.build(map, self);
        }

        public ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables setBackupDataVersionTime(String backupDataVersionTime) {
            this.backupDataVersionTime = backupDataVersionTime;
            return this;
        }
        public String getBackupDataVersionTime() {
            return this.backupDataVersionTime;
        }

        public ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables setConsistentPartitionCnt(Integer consistentPartitionCnt) {
            this.consistentPartitionCnt = consistentPartitionCnt;
            return this;
        }
        public Integer getConsistentPartitionCnt() {
            return this.consistentPartitionCnt;
        }

        public ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables setDelay(Long delay) {
            this.delay = delay;
            return this;
        }
        public Long getDelay() {
            return this.delay;
        }

        public ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables setIsConsistent(Boolean isConsistent) {
            this.isConsistent = isConsistent;
            return this;
        }
        public Boolean getIsConsistent() {
            return this.isConsistent;
        }

        public ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables setIsPartitioned(Boolean isPartitioned) {
            this.isPartitioned = isPartitioned;
            return this;
        }
        public Boolean getIsPartitioned() {
            return this.isPartitioned;
        }

        public ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables setPartitionCnt(Integer partitionCnt) {
            this.partitionCnt = partitionCnt;
            return this;
        }
        public Integer getPartitionCnt() {
            return this.partitionCnt;
        }

        public ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables setPrimaryDataVersionTime(String primaryDataVersionTime) {
            this.primaryDataVersionTime = primaryDataVersionTime;
            return this;
        }
        public String getPrimaryDataVersionTime() {
            return this.primaryDataVersionTime;
        }

        public ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables setSchemaName(String schemaName) {
            this.schemaName = schemaName;
            return this;
        }
        public String getSchemaName() {
            return this.schemaName;
        }

        public ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables setTableId(String tableId) {
            this.tableId = tableId;
            return this;
        }
        public String getTableId() {
            return this.tableId;
        }

        public ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables setTableName(String tableName) {
            this.tableName = tableName;
            return this;
        }
        public String getTableName() {
            return this.tableName;
        }

    }

    public static class ListCrossRegionRepTablesResponseBodyData extends TeaModel {
        /**
         * <p>The list of table replication details on the current page. If no matching replication tasks are found or no matching tables exist on the current page, an empty list is returned.</p>
         */
        @NameInMap("crossRegionRepTables")
        public java.util.List<ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables> crossRegionRepTables;

        /**
         * <p>The page number used for the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Long pageNumber;

        /**
         * <p>The actual maximum number of entries per page used for the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The total number of internal tables that match the query conditions. Only tables that have a cluster storage path are counted.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static ListCrossRegionRepTablesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListCrossRegionRepTablesResponseBodyData self = new ListCrossRegionRepTablesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListCrossRegionRepTablesResponseBodyData setCrossRegionRepTables(java.util.List<ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables> crossRegionRepTables) {
            this.crossRegionRepTables = crossRegionRepTables;
            return this;
        }
        public java.util.List<ListCrossRegionRepTablesResponseBodyDataCrossRegionRepTables> getCrossRegionRepTables() {
            return this.crossRegionRepTables;
        }

        public ListCrossRegionRepTablesResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListCrossRegionRepTablesResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListCrossRegionRepTablesResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
