// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListMaterializedViewsResponseBody extends TeaModel {
    /**
     * <p>The list of materialized views and pagination information.</p>
     */
    @NameInMap("data")
    public ListMaterializedViewsResponseBodyData data;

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
     * <p>The unique ID of the API request. You can provide this ID to troubleshoot API call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListMaterializedViewsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListMaterializedViewsResponseBody self = new ListMaterializedViewsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListMaterializedViewsResponseBody setData(ListMaterializedViewsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListMaterializedViewsResponseBodyData getData() {
        return this.data;
    }

    public ListMaterializedViewsResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListMaterializedViewsResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListMaterializedViewsResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListMaterializedViewsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListMaterializedViewsResponseBodyDataMaterializedViewListRefreshHistory extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("endTime")
        @Deprecated
        public Long endTime;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("instId")
        @Deprecated
        public String instId;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("startTime")
        @Deprecated
        public Long startTime;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("status")
        @Deprecated
        public String status;

        public static ListMaterializedViewsResponseBodyDataMaterializedViewListRefreshHistory build(java.util.Map<String, ?> map) throws Exception {
            ListMaterializedViewsResponseBodyDataMaterializedViewListRefreshHistory self = new ListMaterializedViewsResponseBodyDataMaterializedViewListRefreshHistory();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public ListMaterializedViewsResponseBodyDataMaterializedViewListRefreshHistory setEndTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }
        public Long getEndTime() {
            return this.endTime;
        }

        @Deprecated
        public ListMaterializedViewsResponseBodyDataMaterializedViewListRefreshHistory setInstId(String instId) {
            this.instId = instId;
            return this;
        }
        public String getInstId() {
            return this.instId;
        }

        @Deprecated
        public ListMaterializedViewsResponseBodyDataMaterializedViewListRefreshHistory setStartTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }
        public Long getStartTime() {
            return this.startTime;
        }

        @Deprecated
        public ListMaterializedViewsResponseBodyDataMaterializedViewListRefreshHistory setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ListMaterializedViewsResponseBodyDataMaterializedViewList extends TeaModel {
        /**
         * <p>The creation time of the materialized view. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1795132800000</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         */
        @NameInMap("enableAutoRefresh")
        @Deprecated
        public Boolean enableAutoRefresh;

        /**
         * <p>The recommendation ID corresponding to the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>a7b1d9e0f43c25a8</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("lastRefreshBeginTime")
        @Deprecated
        public Long lastRefreshBeginTime;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("lastRefreshEndTime")
        @Deprecated
        public Long lastRefreshEndTime;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("lifeCycle")
        @Deprecated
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
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("query")
        @Deprecated
        public String query;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("refreshCron")
        @Deprecated
        public String refreshCron;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         */
        @NameInMap("refreshHistory")
        @Deprecated
        public java.util.List<ListMaterializedViewsResponseBodyDataMaterializedViewListRefreshHistory> refreshHistory;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("refreshIntervalMinutes")
        @Deprecated
        public Long refreshIntervalMinutes;

        /**
         * <p>The cumulative saved computing volume, which is calculated by multiplying the scanned data volume by the complexity.</p>
         * 
         * <strong>example:</strong>
         * <p>5368709120</p>
         */
        @NameInMap("savedCalculation")
        public Long savedCalculation;

        /**
         * <p>The saved computing volume on the previous statistical day, which is calculated by multiplying the scanned data volume by the complexity.</p>
         * 
         * <strong>example:</strong>
         * <p>1073741824</p>
         */
        @NameInMap("savedCalculationLastDay")
        public Long savedCalculationLastDay;

        /**
         * <p>The cumulative saved compute resource usage. Unit: CU hours.</p>
         * 
         * <strong>example:</strong>
         * <p>14.5</p>
         */
        @NameInMap("savedCu")
        public Double savedCu;

        /**
         * <p>The saved compute resource usage on the previous statistical day. Unit: CU hours.</p>
         * 
         * <strong>example:</strong>
         * <p>2.8</p>
         */
        @NameInMap("savedCuLastDay")
        public Double savedCuLastDay;

        /**
         * <p>The cumulative saved computing duration of jobs. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>4800</p>
         */
        @NameInMap("savedTime")
        public Long savedTime;

        /**
         * <p>The saved computing duration of jobs on the previous statistical day. Unit: seconds.</p>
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
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("size")
        @Deprecated
        public Long size;

        /**
         * <p>The creation status. Valid values: CREATED (created), CREATING (being created), NOT_CREATE (not created), and UNKNOWN (unknown).</p>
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

        public static ListMaterializedViewsResponseBodyDataMaterializedViewList build(java.util.Map<String, ?> map) throws Exception {
            ListMaterializedViewsResponseBodyDataMaterializedViewList self = new ListMaterializedViewsResponseBodyDataMaterializedViewList();
            return TeaModel.build(map, self);
        }

        public ListMaterializedViewsResponseBodyDataMaterializedViewList setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        @Deprecated
        public ListMaterializedViewsResponseBodyDataMaterializedViewList setEnableAutoRefresh(Boolean enableAutoRefresh) {
            this.enableAutoRefresh = enableAutoRefresh;
            return this;
        }
        public Boolean getEnableAutoRefresh() {
            return this.enableAutoRefresh;
        }

        public ListMaterializedViewsResponseBodyDataMaterializedViewList setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        @Deprecated
        public ListMaterializedViewsResponseBodyDataMaterializedViewList setLastRefreshBeginTime(Long lastRefreshBeginTime) {
            this.lastRefreshBeginTime = lastRefreshBeginTime;
            return this;
        }
        public Long getLastRefreshBeginTime() {
            return this.lastRefreshBeginTime;
        }

        @Deprecated
        public ListMaterializedViewsResponseBodyDataMaterializedViewList setLastRefreshEndTime(Long lastRefreshEndTime) {
            this.lastRefreshEndTime = lastRefreshEndTime;
            return this;
        }
        public Long getLastRefreshEndTime() {
            return this.lastRefreshEndTime;
        }

        @Deprecated
        public ListMaterializedViewsResponseBodyDataMaterializedViewList setLifeCycle(String lifeCycle) {
            this.lifeCycle = lifeCycle;
            return this;
        }
        public String getLifeCycle() {
            return this.lifeCycle;
        }

        public ListMaterializedViewsResponseBodyDataMaterializedViewList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListMaterializedViewsResponseBodyDataMaterializedViewList setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListMaterializedViewsResponseBodyDataMaterializedViewList setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        @Deprecated
        public ListMaterializedViewsResponseBodyDataMaterializedViewList setQuery(String query) {
            this.query = query;
            return this;
        }
        public String getQuery() {
            return this.query;
        }

        @Deprecated
        public ListMaterializedViewsResponseBodyDataMaterializedViewList setRefreshCron(String refreshCron) {
            this.refreshCron = refreshCron;
            return this;
        }
        public String getRefreshCron() {
            return this.refreshCron;
        }

        @Deprecated
        public ListMaterializedViewsResponseBodyDataMaterializedViewList setRefreshHistory(java.util.List<ListMaterializedViewsResponseBodyDataMaterializedViewListRefreshHistory> refreshHistory) {
            this.refreshHistory = refreshHistory;
            return this;
        }
        public java.util.List<ListMaterializedViewsResponseBodyDataMaterializedViewListRefreshHistory> getRefreshHistory() {
            return this.refreshHistory;
        }

        @Deprecated
        public ListMaterializedViewsResponseBodyDataMaterializedViewList setRefreshIntervalMinutes(Long refreshIntervalMinutes) {
            this.refreshIntervalMinutes = refreshIntervalMinutes;
            return this;
        }
        public Long getRefreshIntervalMinutes() {
            return this.refreshIntervalMinutes;
        }

        public ListMaterializedViewsResponseBodyDataMaterializedViewList setSavedCalculation(Long savedCalculation) {
            this.savedCalculation = savedCalculation;
            return this;
        }
        public Long getSavedCalculation() {
            return this.savedCalculation;
        }

        public ListMaterializedViewsResponseBodyDataMaterializedViewList setSavedCalculationLastDay(Long savedCalculationLastDay) {
            this.savedCalculationLastDay = savedCalculationLastDay;
            return this;
        }
        public Long getSavedCalculationLastDay() {
            return this.savedCalculationLastDay;
        }

        public ListMaterializedViewsResponseBodyDataMaterializedViewList setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        public ListMaterializedViewsResponseBodyDataMaterializedViewList setSavedCuLastDay(Double savedCuLastDay) {
            this.savedCuLastDay = savedCuLastDay;
            return this;
        }
        public Double getSavedCuLastDay() {
            return this.savedCuLastDay;
        }

        public ListMaterializedViewsResponseBodyDataMaterializedViewList setSavedTime(Long savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Long getSavedTime() {
            return this.savedTime;
        }

        public ListMaterializedViewsResponseBodyDataMaterializedViewList setSavedTimeLastDay(Long savedTimeLastDay) {
            this.savedTimeLastDay = savedTimeLastDay;
            return this;
        }
        public Long getSavedTimeLastDay() {
            return this.savedTimeLastDay;
        }

        public ListMaterializedViewsResponseBodyDataMaterializedViewList setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

        @Deprecated
        public ListMaterializedViewsResponseBodyDataMaterializedViewList setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

        public ListMaterializedViewsResponseBodyDataMaterializedViewList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListMaterializedViewsResponseBodyDataMaterializedViewList setUsedCount(Long usedCount) {
            this.usedCount = usedCount;
            return this;
        }
        public Long getUsedCount() {
            return this.usedCount;
        }

        public ListMaterializedViewsResponseBodyDataMaterializedViewList setUsedCountLastDay(Long usedCountLastDay) {
            this.usedCountLastDay = usedCountLastDay;
            return this;
        }
        public Long getUsedCountLastDay() {
            return this.usedCountLastDay;
        }

    }

    public static class ListMaterializedViewsResponseBodyData extends TeaModel {
        /**
         * <p>The materialized views that meet the query conditions and their benefits.</p>
         */
        @NameInMap("materializedViewList")
        public java.util.List<ListMaterializedViewsResponseBodyDataMaterializedViewList> materializedViewList;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Long pageNumber;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The total number of records that meet the conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static ListMaterializedViewsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListMaterializedViewsResponseBodyData self = new ListMaterializedViewsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListMaterializedViewsResponseBodyData setMaterializedViewList(java.util.List<ListMaterializedViewsResponseBodyDataMaterializedViewList> materializedViewList) {
            this.materializedViewList = materializedViewList;
            return this;
        }
        public java.util.List<ListMaterializedViewsResponseBodyDataMaterializedViewList> getMaterializedViewList() {
            return this.materializedViewList;
        }

        public ListMaterializedViewsResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListMaterializedViewsResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListMaterializedViewsResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
