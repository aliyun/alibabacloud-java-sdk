// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMaterializedViewResponseBody extends TeaModel {
    /**
     * <p>The details and benefits of the materialized view.</p>
     */
    @NameInMap("data")
    public GetMaterializedViewResponseBodyData data;

    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidArgument</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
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
     * <p>The unique identifier of the API request. Provide this identifier when troubleshooting call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetMaterializedViewResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMaterializedViewResponseBody self = new GetMaterializedViewResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMaterializedViewResponseBody setData(GetMaterializedViewResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetMaterializedViewResponseBodyData getData() {
        return this.data;
    }

    public GetMaterializedViewResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetMaterializedViewResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetMaterializedViewResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetMaterializedViewResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetMaterializedViewResponseBodyDataRefreshHistory extends TeaModel {
        /**
         * <p>The end time of the refresh, represented as a Unix timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1795132800</p>
         */
        @NameInMap("endTime")
        public Long endTime;

        /**
         * <p>The instance ID of the refresh job.</p>
         * 
         * <strong>example:</strong>
         * <p>20261120000000000g1a2b3c4</p>
         */
        @NameInMap("instId")
        public String instId;

        /**
         * <p>The start time of the refresh, represented as a Unix timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1795132800</p>
         */
        @NameInMap("startTime")
        public Long startTime;

        /**
         * <p>The execution status of the refresh job.</p>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        @NameInMap("status")
        public String status;

        public static GetMaterializedViewResponseBodyDataRefreshHistory build(java.util.Map<String, ?> map) throws Exception {
            GetMaterializedViewResponseBodyDataRefreshHistory self = new GetMaterializedViewResponseBodyDataRefreshHistory();
            return TeaModel.build(map, self);
        }

        public GetMaterializedViewResponseBodyDataRefreshHistory setEndTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }
        public Long getEndTime() {
            return this.endTime;
        }

        public GetMaterializedViewResponseBodyDataRefreshHistory setInstId(String instId) {
            this.instId = instId;
            return this;
        }
        public String getInstId() {
            return this.instId;
        }

        public GetMaterializedViewResponseBodyDataRefreshHistory setStartTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }
        public Long getStartTime() {
            return this.startTime;
        }

        public GetMaterializedViewResponseBodyDataRefreshHistory setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class GetMaterializedViewResponseBodyData extends TeaModel {
        /**
         * <p>The creation time of the materialized view, represented as a Unix timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1795132800000</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p>Indicates whether automatic refresh is enabled.</p>
         */
        @NameInMap("enableAutoRefresh")
        public Boolean enableAutoRefresh;

        /**
         * <p>The recommendation identifier corresponding to the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>a7b1d9e0f43c25a8</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>Indicates whether the materialized view is a partitioned table.</p>
         */
        @NameInMap("isPartitioned")
        public Boolean isPartitioned;

        /**
         * <p>The most recent modification time of the materialized view table schema, represented as a Unix timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1795132800000</p>
         */
        @NameInMap("lastDDLTime")
        public Long lastDDLTime;

        /**
         * <p>The most recent modification time of the materialized view data, represented as a Unix timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1795132800000</p>
         */
        @NameInMap("lastModifyTime")
        public Long lastModifyTime;

        /**
         * <p>The start time of the most recent refresh, represented as a Unix timestamp in seconds. The value is 0 if no refresh record exists.</p>
         * 
         * <strong>example:</strong>
         * <p>1795132800</p>
         */
        @NameInMap("lastRefreshBeginTime")
        public Long lastRefreshBeginTime;

        /**
         * <p>The end time of the most recent refresh, represented as a Unix timestamp in seconds. The value is 0 if no refresh record exists.</p>
         * 
         * <strong>example:</strong>
         * <p>1795132800</p>
         */
        @NameInMap("lastRefreshEndTime")
        public Long lastRefreshEndTime;

        /**
         * <p>The lifecycle of the materialized view, in days.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("lifeCycle")
        public String lifeCycle;

        /**
         * <p>The name of the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>mv_sales_daily</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The owner of the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>example_owner</p>
         */
        @NameInMap("owner")
        public String owner;

        /**
         * <p>The name of the MaxCompute project.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The query statement in the definition of the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT sales_date, SUM(amount) AS amount FROM sales GROUP BY sales_date</p>
         */
        @NameInMap("query")
        public String query;

        /**
         * <p>The cron expression for automatic refresh.</p>
         * 
         * <strong>example:</strong>
         * <p>0 0 * * * ?</p>
         */
        @NameInMap("refreshCron")
        public String refreshCron;

        /**
         * <p>The refresh history of the materialized view.</p>
         */
        @NameInMap("refreshHistory")
        public java.util.List<GetMaterializedViewResponseBodyDataRefreshHistory> refreshHistory;

        /**
         * <p>The automatic refresh interval, in minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("refreshIntervalMinutes")
        public Long refreshIntervalMinutes;

        /**
         * <p>The number of rows recorded in the view. This field is omitted if no statistical result is available.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("rowCount")
        public Long rowCount;

        /**
         * <p>The cumulative amount of saved calculations, calculated by multiplying the scan volume by the complexity.</p>
         * 
         * <strong>example:</strong>
         * <p>5368709120</p>
         */
        @NameInMap("savedCalculation")
        public Long savedCalculation;

        /**
         * <p>The amount of saved calculations on the previous statistical day, calculated by multiplying the scan volume by the complexity.</p>
         * 
         * <strong>example:</strong>
         * <p>1073741824</p>
         */
        @NameInMap("savedCalculationLastDay")
        public Long savedCalculationLastDay;

        /**
         * <p>The cumulative saved compute resource usage, measured in CU hours.</p>
         * 
         * <strong>example:</strong>
         * <p>14.5</p>
         */
        @NameInMap("savedCu")
        public Double savedCu;

        /**
         * <p>The saved compute resource usage on the previous statistical day, measured in CU hours.</p>
         * 
         * <strong>example:</strong>
         * <p>2.8</p>
         */
        @NameInMap("savedCuLastDay")
        public Double savedCuLastDay;

        /**
         * <p>The cumulative job computing time saved, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>4800</p>
         */
        @NameInMap("savedTime")
        public Long savedTime;

        /**
         * <p>The job computing time saved on the previous statistical day, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>900</p>
         */
        @NameInMap("savedTimeLastDay")
        public Long savedTimeLastDay;

        /**
         * <p>The name of the schema to which the materialized view belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("schema")
        public String schema;

        /**
         * <p>The storage space occupied by the materialized view, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1048576</p>
         */
        @NameInMap("size")
        public Long size;

        /**
         * <p>The creation status. Valid values: CREATED: Created. CREATING: Creating. NOT_CREATE: Not created. UNKNOWN: Unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>CREATED</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The cumulative number of times the materialized view has been used by jobs.</p>
         * 
         * <strong>example:</strong>
         * <p>36</p>
         */
        @NameInMap("usedCount")
        public Long usedCount;

        /**
         * <p>The number of times the materialized view was used by jobs on the previous statistical day.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("usedCountLastDay")
        public Long usedCountLastDay;

        public static GetMaterializedViewResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetMaterializedViewResponseBodyData self = new GetMaterializedViewResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetMaterializedViewResponseBodyData setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetMaterializedViewResponseBodyData setEnableAutoRefresh(Boolean enableAutoRefresh) {
            this.enableAutoRefresh = enableAutoRefresh;
            return this;
        }
        public Boolean getEnableAutoRefresh() {
            return this.enableAutoRefresh;
        }

        public GetMaterializedViewResponseBodyData setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetMaterializedViewResponseBodyData setIsPartitioned(Boolean isPartitioned) {
            this.isPartitioned = isPartitioned;
            return this;
        }
        public Boolean getIsPartitioned() {
            return this.isPartitioned;
        }

        public GetMaterializedViewResponseBodyData setLastDDLTime(Long lastDDLTime) {
            this.lastDDLTime = lastDDLTime;
            return this;
        }
        public Long getLastDDLTime() {
            return this.lastDDLTime;
        }

        public GetMaterializedViewResponseBodyData setLastModifyTime(Long lastModifyTime) {
            this.lastModifyTime = lastModifyTime;
            return this;
        }
        public Long getLastModifyTime() {
            return this.lastModifyTime;
        }

        public GetMaterializedViewResponseBodyData setLastRefreshBeginTime(Long lastRefreshBeginTime) {
            this.lastRefreshBeginTime = lastRefreshBeginTime;
            return this;
        }
        public Long getLastRefreshBeginTime() {
            return this.lastRefreshBeginTime;
        }

        public GetMaterializedViewResponseBodyData setLastRefreshEndTime(Long lastRefreshEndTime) {
            this.lastRefreshEndTime = lastRefreshEndTime;
            return this;
        }
        public Long getLastRefreshEndTime() {
            return this.lastRefreshEndTime;
        }

        public GetMaterializedViewResponseBodyData setLifeCycle(String lifeCycle) {
            this.lifeCycle = lifeCycle;
            return this;
        }
        public String getLifeCycle() {
            return this.lifeCycle;
        }

        public GetMaterializedViewResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetMaterializedViewResponseBodyData setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetMaterializedViewResponseBodyData setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public GetMaterializedViewResponseBodyData setQuery(String query) {
            this.query = query;
            return this;
        }
        public String getQuery() {
            return this.query;
        }

        public GetMaterializedViewResponseBodyData setRefreshCron(String refreshCron) {
            this.refreshCron = refreshCron;
            return this;
        }
        public String getRefreshCron() {
            return this.refreshCron;
        }

        public GetMaterializedViewResponseBodyData setRefreshHistory(java.util.List<GetMaterializedViewResponseBodyDataRefreshHistory> refreshHistory) {
            this.refreshHistory = refreshHistory;
            return this;
        }
        public java.util.List<GetMaterializedViewResponseBodyDataRefreshHistory> getRefreshHistory() {
            return this.refreshHistory;
        }

        public GetMaterializedViewResponseBodyData setRefreshIntervalMinutes(Long refreshIntervalMinutes) {
            this.refreshIntervalMinutes = refreshIntervalMinutes;
            return this;
        }
        public Long getRefreshIntervalMinutes() {
            return this.refreshIntervalMinutes;
        }

        public GetMaterializedViewResponseBodyData setRowCount(Long rowCount) {
            this.rowCount = rowCount;
            return this;
        }
        public Long getRowCount() {
            return this.rowCount;
        }

        public GetMaterializedViewResponseBodyData setSavedCalculation(Long savedCalculation) {
            this.savedCalculation = savedCalculation;
            return this;
        }
        public Long getSavedCalculation() {
            return this.savedCalculation;
        }

        public GetMaterializedViewResponseBodyData setSavedCalculationLastDay(Long savedCalculationLastDay) {
            this.savedCalculationLastDay = savedCalculationLastDay;
            return this;
        }
        public Long getSavedCalculationLastDay() {
            return this.savedCalculationLastDay;
        }

        public GetMaterializedViewResponseBodyData setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        public GetMaterializedViewResponseBodyData setSavedCuLastDay(Double savedCuLastDay) {
            this.savedCuLastDay = savedCuLastDay;
            return this;
        }
        public Double getSavedCuLastDay() {
            return this.savedCuLastDay;
        }

        public GetMaterializedViewResponseBodyData setSavedTime(Long savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Long getSavedTime() {
            return this.savedTime;
        }

        public GetMaterializedViewResponseBodyData setSavedTimeLastDay(Long savedTimeLastDay) {
            this.savedTimeLastDay = savedTimeLastDay;
            return this;
        }
        public Long getSavedTimeLastDay() {
            return this.savedTimeLastDay;
        }

        public GetMaterializedViewResponseBodyData setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

        public GetMaterializedViewResponseBodyData setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

        public GetMaterializedViewResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetMaterializedViewResponseBodyData setUsedCount(Long usedCount) {
            this.usedCount = usedCount;
            return this;
        }
        public Long getUsedCount() {
            return this.usedCount;
        }

        public GetMaterializedViewResponseBodyData setUsedCountLastDay(Long usedCountLastDay) {
            this.usedCountLastDay = usedCountLastDay;
            return this;
        }
        public Long getUsedCountLastDay() {
            return this.usedCountLastDay;
        }

    }

}
