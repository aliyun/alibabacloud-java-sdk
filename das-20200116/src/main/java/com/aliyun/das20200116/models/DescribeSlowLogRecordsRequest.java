// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.das20200116.models;

import com.aliyun.tea.*;

public class DescribeSlowLogRecordsRequest extends TeaModel {
    /**
     * <p>Specifies whether to sort the results in ascending order. Default value: <strong>true</strong>.</p>
     * <ul>
     * <li><strong>true</strong>: Yes.</li>
     * <li><strong>false</strong>: No.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Asc")
    public Boolean asc;

    /**
     * <p>The end time of the query. The time is a UNIX timestamp in milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1634972640000</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The list of filter conditions.</p>
     */
    @NameInMap("Filters")
    public java.util.List<DescribeSlowLogRecordsRequestFilters> filters;

    /**
     * <p>The instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-8vbk4xz99su8****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The node ID.</p>
     * 
     * <strong>example:</strong>
     * <p>pi-d9j9fe7wq7t9i****</p>
     */
    @NameInMap("NodeId")
    public String nodeId;

    /**
     * <ul>
     * <li><p><strong>Common to all engines</strong> </p>
     * <ul>
     * <li>QueryTimeSeconds: the query duration in seconds.</li>
     * <li>Timestamp: the timestamp.</li>
     * </ul>
     * </li>
     * <li><p><strong>SQL-based engines (MySQL, PolarDB for MySQL, PostgreSQL, PolarDB for PostgreSQL, PolarDB for Oracle, and PolarDB-X DN)</strong></p>
     * <ul>
     * <li>LockTimeSeconds: the lock duration in seconds.</li>
     * <li>RowsExamined: the number of examined rows.</li>
     * <li>RowsSent: the number of returned rows.</li>
     * </ul>
     * </li>
     * <li><p><strong>MongoDB</strong></p>
     * <ul>
     * <li>KeysExamined: the number of scanned index entries.</li>
     * <li>DocExamined: the number of scanned documents.</li>
     * <li>ReturnNum: the number of returned rows.</li>
     * </ul>
     * </li>
     * <li><p><strong>SQL Server</strong></p>
     * <ul>
     * <li>CPUTimeSeconds: the CPU time.</li>
     * <li>IOWrites: the number of I/O writes.</li>
     * <li>LastRowsCountAffected: the number of rows affected by the last operation.</li>
     * <li>LogicalIOReads: the number of logical I/O reads.</li>
     * <li>PhysicalIOReads: the number of physical I/O reads.</li>
     * <li>RowsCountAffected: the number of affected rows.</li>
     * </ul>
     * </li>
     * <li><p><strong>PolarDB-X CN</strong></p>
     * <ul>
     * <li>RowsSent: the number of returned or updated rows.</li>
     * <li>Frows: the number of fetched rows.</li>
     * <li>Scnt: the number of physical SQL statements.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>QueryTimeSeconds</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The page number. Pages start from 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The start time of the query. The time is a UNIX timestamp in milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1596177993000</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    public static DescribeSlowLogRecordsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSlowLogRecordsRequest self = new DescribeSlowLogRecordsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSlowLogRecordsRequest setAsc(Boolean asc) {
        this.asc = asc;
        return this;
    }
    public Boolean getAsc() {
        return this.asc;
    }

    public DescribeSlowLogRecordsRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public DescribeSlowLogRecordsRequest setFilters(java.util.List<DescribeSlowLogRecordsRequestFilters> filters) {
        this.filters = filters;
        return this;
    }
    public java.util.List<DescribeSlowLogRecordsRequestFilters> getFilters() {
        return this.filters;
    }

    public DescribeSlowLogRecordsRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeSlowLogRecordsRequest setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }
    public String getNodeId() {
        return this.nodeId;
    }

    public DescribeSlowLogRecordsRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public DescribeSlowLogRecordsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeSlowLogRecordsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeSlowLogRecordsRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public static class DescribeSlowLogRecordsRequestFilters extends TeaModel {
        /**
         * <p>The filter parameter.</p>
         * <blockquote>
         * <p>For more information, see the supplementary notes.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The value of the filter parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        @NameInMap("Value")
        public String value;

        public static DescribeSlowLogRecordsRequestFilters build(java.util.Map<String, ?> map) throws Exception {
            DescribeSlowLogRecordsRequestFilters self = new DescribeSlowLogRecordsRequestFilters();
            return TeaModel.build(map, self);
        }

        public DescribeSlowLogRecordsRequestFilters setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeSlowLogRecordsRequestFilters setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
