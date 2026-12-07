// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListCrossRegionReplicationsResponseBody extends TeaModel {
    /**
     * <p>The paging query results, which include the list of replication tasks on the current page and the paging information.</p>
     */
    @NameInMap("data")
    public ListCrossRegionReplicationsResponseBodyData data;

    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>NO_PERMISSION</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Access denied.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the request.</p>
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

    public static ListCrossRegionReplicationsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListCrossRegionReplicationsResponseBody self = new ListCrossRegionReplicationsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListCrossRegionReplicationsResponseBody setData(ListCrossRegionReplicationsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListCrossRegionReplicationsResponseBodyData getData() {
        return this.data;
    }

    public ListCrossRegionReplicationsResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListCrossRegionReplicationsResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListCrossRegionReplicationsResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListCrossRegionReplicationsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications extends TeaModel {
        /**
         * <p>The ID of the backup region for the replication task.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("backupRegion")
        public String backupRegion;

        /**
         * <p>The creation time of the replication task. The time is displayed in UTC+8 in the yyyy-MM-dd HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01 09:30:00</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The ID of the cross-region replication task.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("id")
        public Long id;

        /**
         * <p>The time of the most recent backup security snapshot. The time is displayed in UTC+8 in the yyyy-MM-dd HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-03 16:20:00</p>
         */
        @NameInMap("lastBackupTime")
        public String lastBackupTime;

        /**
         * <p>The name of the MaxCompute project that serves as the replication source.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("projectName")
        public String projectName;

        /**
         * <p>The ID of the region where the source project resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The cross-region replication transfer volume of the task on the current day.</p>
         * 
         * <strong>example:</strong>
         * <p>131072</p>
         */
        @NameInMap("repFlowDataSize")
        public Long repFlowDataSize;

        /**
         * <p>The amount of data replicated in the backup region.</p>
         * 
         * <strong>example:</strong>
         * <p>524288</p>
         */
        @NameInMap("replicatedDataSize")
        public Long replicatedDataSize;

        /**
         * <p>The total amount of data in the source project.</p>
         * 
         * <strong>example:</strong>
         * <p>1048576</p>
         */
        @NameInMap("totalDataSize")
        public Long totalDataSize;

        /**
         * <p>The estimated cumulative cross-region replication traffic. Currently, this value is the amount of data replicated in the backup region.</p>
         * 
         * <strong>example:</strong>
         * <p>524288</p>
         */
        @NameInMap("totalRepDataSize")
        public Long totalRepDataSize;

        public static ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications build(java.util.Map<String, ?> map) throws Exception {
            ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications self = new ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications();
            return TeaModel.build(map, self);
        }

        public ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications setBackupRegion(String backupRegion) {
            this.backupRegion = backupRegion;
            return this;
        }
        public String getBackupRegion() {
            return this.backupRegion;
        }

        public ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications setLastBackupTime(String lastBackupTime) {
            this.lastBackupTime = lastBackupTime;
            return this;
        }
        public String getLastBackupTime() {
            return this.lastBackupTime;
        }

        public ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications setRepFlowDataSize(Long repFlowDataSize) {
            this.repFlowDataSize = repFlowDataSize;
            return this;
        }
        public Long getRepFlowDataSize() {
            return this.repFlowDataSize;
        }

        public ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications setReplicatedDataSize(Long replicatedDataSize) {
            this.replicatedDataSize = replicatedDataSize;
            return this;
        }
        public Long getReplicatedDataSize() {
            return this.replicatedDataSize;
        }

        public ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications setTotalDataSize(Long totalDataSize) {
            this.totalDataSize = totalDataSize;
            return this;
        }
        public Long getTotalDataSize() {
            return this.totalDataSize;
        }

        public ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications setTotalRepDataSize(Long totalRepDataSize) {
            this.totalRepDataSize = totalRepDataSize;
            return this;
        }
        public Long getTotalRepDataSize() {
            return this.totalRepDataSize;
        }

    }

    public static class ListCrossRegionReplicationsResponseBodyData extends TeaModel {
        /**
         * <p>The list of cross-region replication tasks on the current page. An empty list is returned if no matching tasks are found on the current page.</p>
         */
        @NameInMap("crossRegionReplications")
        public java.util.List<ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications> crossRegionReplications;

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
         * <p>The total number of tasks that meet the filter conditions across all pages.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static ListCrossRegionReplicationsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListCrossRegionReplicationsResponseBodyData self = new ListCrossRegionReplicationsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListCrossRegionReplicationsResponseBodyData setCrossRegionReplications(java.util.List<ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications> crossRegionReplications) {
            this.crossRegionReplications = crossRegionReplications;
            return this;
        }
        public java.util.List<ListCrossRegionReplicationsResponseBodyDataCrossRegionReplications> getCrossRegionReplications() {
            return this.crossRegionReplications;
        }

        public ListCrossRegionReplicationsResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListCrossRegionReplicationsResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListCrossRegionReplicationsResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
