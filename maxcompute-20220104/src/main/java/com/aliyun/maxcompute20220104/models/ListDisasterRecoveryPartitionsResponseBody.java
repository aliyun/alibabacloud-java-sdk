// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListDisasterRecoveryPartitionsResponseBody extends TeaModel {
    /**
     * <p>The query results of zone-disaster recovery partitions for the project and table.</p>
     */
    @NameInMap("data")
    public ListDisasterRecoveryPartitionsResponseBodyData data;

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
     * <p>The status code in the response body. This parameter is empty if the query is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the request, which can be used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>4C10A9B2-301D-4D8F-A772-7EC99C000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListDisasterRecoveryPartitionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDisasterRecoveryPartitionsResponseBody self = new ListDisasterRecoveryPartitionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDisasterRecoveryPartitionsResponseBody setData(ListDisasterRecoveryPartitionsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListDisasterRecoveryPartitionsResponseBodyData getData() {
        return this.data;
    }

    public ListDisasterRecoveryPartitionsResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListDisasterRecoveryPartitionsResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListDisasterRecoveryPartitionsResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListDisasterRecoveryPartitionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListDisasterRecoveryPartitionsResponseBodyDataDisasterRecoveriesPartitions extends TeaModel {
        /**
         * <p>The key is the zone ID and the value is the disaster recovery readiness status of the partition. The same value is returned for the same partition across all configured zones. An empty object is returned if no zone is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cn-hangzhou-h&quot;:100.0,&quot;cn-hangzhou-i&quot;:100.0}</p>
         */
        @NameInMap("azStatus")
        public java.util.Map<String, Float> azStatus;

        /**
         * <p>The logical data size of the partition, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1048576</p>
         */
        @NameInMap("dataSize")
        public Long dataSize;

        /**
         * <p>This parameter is not returned by the current API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("id")
        public Long id;

        /**
         * <p>The last modified time of the partition, represented as a UNIX timestamp in milliseconds. 0 is returned if the modification time is unavailable.</p>
         * 
         * <strong>example:</strong>
         * <p>1735689600000</p>
         */
        @NameInMap("lastModifiedTime")
        public Long lastModifiedTime;

        /**
         * <p>The name of the partition.</p>
         * 
         * <strong>example:</strong>
         * <p>ds=20250101</p>
         */
        @NameInMap("partitionName")
        public String partitionName;

        /**
         * <p>The name of the project to which the partition belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_project</p>
         */
        @NameInMap("projectName")
        public String projectName;

        /**
         * <p>This parameter is not returned by the current API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The name of the schema to which the partition belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("schemaName")
        public String schemaName;

        /**
         * <p>The name of the table to which the partition belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>sales_detail</p>
         */
        @NameInMap("tableName")
        public String tableName;

        public static ListDisasterRecoveryPartitionsResponseBodyDataDisasterRecoveriesPartitions build(java.util.Map<String, ?> map) throws Exception {
            ListDisasterRecoveryPartitionsResponseBodyDataDisasterRecoveriesPartitions self = new ListDisasterRecoveryPartitionsResponseBodyDataDisasterRecoveriesPartitions();
            return TeaModel.build(map, self);
        }

        public ListDisasterRecoveryPartitionsResponseBodyDataDisasterRecoveriesPartitions setAzStatus(java.util.Map<String, Float> azStatus) {
            this.azStatus = azStatus;
            return this;
        }
        public java.util.Map<String, Float> getAzStatus() {
            return this.azStatus;
        }

        public ListDisasterRecoveryPartitionsResponseBodyDataDisasterRecoveriesPartitions setDataSize(Long dataSize) {
            this.dataSize = dataSize;
            return this;
        }
        public Long getDataSize() {
            return this.dataSize;
        }

        public ListDisasterRecoveryPartitionsResponseBodyDataDisasterRecoveriesPartitions setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListDisasterRecoveryPartitionsResponseBodyDataDisasterRecoveriesPartitions setLastModifiedTime(Long lastModifiedTime) {
            this.lastModifiedTime = lastModifiedTime;
            return this;
        }
        public Long getLastModifiedTime() {
            return this.lastModifiedTime;
        }

        public ListDisasterRecoveryPartitionsResponseBodyDataDisasterRecoveriesPartitions setPartitionName(String partitionName) {
            this.partitionName = partitionName;
            return this;
        }
        public String getPartitionName() {
            return this.partitionName;
        }

        public ListDisasterRecoveryPartitionsResponseBodyDataDisasterRecoveriesPartitions setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public ListDisasterRecoveryPartitionsResponseBodyDataDisasterRecoveriesPartitions setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListDisasterRecoveryPartitionsResponseBodyDataDisasterRecoveriesPartitions setSchemaName(String schemaName) {
            this.schemaName = schemaName;
            return this;
        }
        public String getSchemaName() {
            return this.schemaName;
        }

        public ListDisasterRecoveryPartitionsResponseBodyDataDisasterRecoveriesPartitions setTableName(String tableName) {
            this.tableName = tableName;
            return this;
        }
        public String getTableName() {
            return this.tableName;
        }

    }

    public static class ListDisasterRecoveryPartitionsResponseBodyData extends TeaModel {
        /**
         * <p>The list of partitions on the current page. If there are no records on the current page, the list is [] and the pagination fields are omitted in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("disasterRecoveriesPartitions")
        public java.util.List<ListDisasterRecoveryPartitionsResponseBodyDataDisasterRecoveriesPartitions> disasterRecoveriesPartitions;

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
         * <p>The total number of partitions that meet the filtering conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static ListDisasterRecoveryPartitionsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListDisasterRecoveryPartitionsResponseBodyData self = new ListDisasterRecoveryPartitionsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListDisasterRecoveryPartitionsResponseBodyData setDisasterRecoveriesPartitions(java.util.List<ListDisasterRecoveryPartitionsResponseBodyDataDisasterRecoveriesPartitions> disasterRecoveriesPartitions) {
            this.disasterRecoveriesPartitions = disasterRecoveriesPartitions;
            return this;
        }
        public java.util.List<ListDisasterRecoveryPartitionsResponseBodyDataDisasterRecoveriesPartitions> getDisasterRecoveriesPartitions() {
            return this.disasterRecoveriesPartitions;
        }

        public ListDisasterRecoveryPartitionsResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListDisasterRecoveryPartitionsResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListDisasterRecoveryPartitionsResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
