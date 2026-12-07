// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListDisasterRecoveryTablesResponseBody extends TeaModel {
    /**
     * <p>The query results of zone-disaster recovery tables in the project.</p>
     */
    @NameInMap("data")
    public ListDisasterRecoveryTablesResponseBodyData data;

    /**
     * <p>The error code. This parameter is empty if the query is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>NO_PERMISSION</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This parameter is empty if the query is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Access denied.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code in the response body. This parameter is empty if the query is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the request. You can use this ID to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>4C10A9B2-301D-4D8F-A772-7EC99C000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListDisasterRecoveryTablesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDisasterRecoveryTablesResponseBody self = new ListDisasterRecoveryTablesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDisasterRecoveryTablesResponseBody setData(ListDisasterRecoveryTablesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListDisasterRecoveryTablesResponseBodyData getData() {
        return this.data;
    }

    public ListDisasterRecoveryTablesResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListDisasterRecoveryTablesResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListDisasterRecoveryTablesResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListDisasterRecoveryTablesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListDisasterRecoveryTablesResponseBodyDataDisasterRecoveriesTables extends TeaModel {
        /**
         * <p>The key is the zone ID, and the value is the disaster recovery coverage percentage of the table. For partitioned tables, this value is calculated based on the proportion of partitions included in the statistics that meet the disaster recovery storage conditions. For non-partitioned tables, the value is 0 or 100. The same percentage is returned for the same table across all configured zones.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cn-hangzhou-h&quot;:75.0,&quot;cn-hangzhou-i&quot;:75.0}</p>
         */
        @NameInMap("azStatus")
        public java.util.Map<String, Float> azStatus;

        /**
         * <p>The logical data size of the table, in bytes. For partitioned tables, this value is the sum of the data sizes of the partitions included in the statistics.</p>
         * 
         * <strong>example:</strong>
         * <p>1048576</p>
         */
        @NameInMap("dataSize")
        public Long dataSize;

        /**
         * <p>This field is not returned by the current API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("id")
        public Long id;

        /**
         * <p>Specifies whether the table is a partitioned table.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("isPartitioned")
        public Boolean isPartitioned;

        /**
         * <p>The last modification time, represented as a UNIX timestamp in milliseconds. For partitioned tables, this value is the most recent modification time among the partitions included in the statistics. If the time is missing, 0 is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>1735689600000</p>
         */
        @NameInMap("lastModifiedTime")
        public Long lastModifiedTime;

        /**
         * <p>The name of the project to which the table belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_project</p>
         */
        @NameInMap("projectName")
        public String projectName;

        /**
         * <p>This field is not returned by the current API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The name of the schema to which the table belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("schemaName")
        public String schemaName;

        /**
         * <p>The name of the table.</p>
         * 
         * <strong>example:</strong>
         * <p>sales_detail</p>
         */
        @NameInMap("tableName")
        public String tableName;

        public static ListDisasterRecoveryTablesResponseBodyDataDisasterRecoveriesTables build(java.util.Map<String, ?> map) throws Exception {
            ListDisasterRecoveryTablesResponseBodyDataDisasterRecoveriesTables self = new ListDisasterRecoveryTablesResponseBodyDataDisasterRecoveriesTables();
            return TeaModel.build(map, self);
        }

        public ListDisasterRecoveryTablesResponseBodyDataDisasterRecoveriesTables setAzStatus(java.util.Map<String, Float> azStatus) {
            this.azStatus = azStatus;
            return this;
        }
        public java.util.Map<String, Float> getAzStatus() {
            return this.azStatus;
        }

        public ListDisasterRecoveryTablesResponseBodyDataDisasterRecoveriesTables setDataSize(Long dataSize) {
            this.dataSize = dataSize;
            return this;
        }
        public Long getDataSize() {
            return this.dataSize;
        }

        public ListDisasterRecoveryTablesResponseBodyDataDisasterRecoveriesTables setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListDisasterRecoveryTablesResponseBodyDataDisasterRecoveriesTables setIsPartitioned(Boolean isPartitioned) {
            this.isPartitioned = isPartitioned;
            return this;
        }
        public Boolean getIsPartitioned() {
            return this.isPartitioned;
        }

        public ListDisasterRecoveryTablesResponseBodyDataDisasterRecoveriesTables setLastModifiedTime(Long lastModifiedTime) {
            this.lastModifiedTime = lastModifiedTime;
            return this;
        }
        public Long getLastModifiedTime() {
            return this.lastModifiedTime;
        }

        public ListDisasterRecoveryTablesResponseBodyDataDisasterRecoveriesTables setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public ListDisasterRecoveryTablesResponseBodyDataDisasterRecoveriesTables setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListDisasterRecoveryTablesResponseBodyDataDisasterRecoveriesTables setSchemaName(String schemaName) {
            this.schemaName = schemaName;
            return this;
        }
        public String getSchemaName() {
            return this.schemaName;
        }

        public ListDisasterRecoveryTablesResponseBodyDataDisasterRecoveriesTables setTableName(String tableName) {
            this.tableName = tableName;
            return this;
        }
        public String getTableName() {
            return this.tableName;
        }

    }

    public static class ListDisasterRecoveryTablesResponseBodyData extends TeaModel {
        /**
         * <p>The list of tables on the current page. If no records exist on the current page, the list is [] and the pagination fields are omitted in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("disasterRecoveriesTables")
        public java.util.List<ListDisasterRecoveryTablesResponseBodyDataDisasterRecoveriesTables> disasterRecoveriesTables;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Long pageNumber;

        /**
         * <p>The actual page size.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The total number of tables that meet the filtering conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static ListDisasterRecoveryTablesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListDisasterRecoveryTablesResponseBodyData self = new ListDisasterRecoveryTablesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListDisasterRecoveryTablesResponseBodyData setDisasterRecoveriesTables(java.util.List<ListDisasterRecoveryTablesResponseBodyDataDisasterRecoveriesTables> disasterRecoveriesTables) {
            this.disasterRecoveriesTables = disasterRecoveriesTables;
            return this;
        }
        public java.util.List<ListDisasterRecoveryTablesResponseBodyDataDisasterRecoveriesTables> getDisasterRecoveriesTables() {
            return this.disasterRecoveriesTables;
        }

        public ListDisasterRecoveryTablesResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListDisasterRecoveryTablesResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListDisasterRecoveryTablesResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
