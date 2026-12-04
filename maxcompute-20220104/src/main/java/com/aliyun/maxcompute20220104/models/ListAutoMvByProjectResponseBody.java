// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoMvByProjectResponseBody extends TeaModel {
    /**
     * <p>The list of automatic materialized view benefits and the pagination information.</p>
     */
    @NameInMap("data")
    public ListAutoMvByProjectResponseBodyData data;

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

    public static ListAutoMvByProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAutoMvByProjectResponseBody self = new ListAutoMvByProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAutoMvByProjectResponseBody setData(ListAutoMvByProjectResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListAutoMvByProjectResponseBodyData getData() {
        return this.data;
    }

    public ListAutoMvByProjectResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListAutoMvByProjectResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListAutoMvByProjectResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListAutoMvByProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAutoMvByProjectResponseBodyDataAutoMvInfoList extends TeaModel {
        /**
         * <p>The amount of storage occupied by the view. The unit is specified by costStorageUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("costStorage")
        public Double costStorage;

        /**
         * <p>The unit of the storage occupied by the view.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("costStorageUnit")
        public String costStorageUnit;

        /**
         * <p>The number of times the automatic materialized view is used to accelerate jobs.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("count")
        public Long count;

        /**
         * <p>The time when the view was created. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1764547200</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p>The name of the automatic materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>mv_sales_daily</p>
         */
        @NameInMap("mv")
        public String mv;

        /**
         * <p>The name of the MaxCompute project.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The amount of computation data saved. The unit is specified by savedCalculationUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>180</p>
         */
        @NameInMap("savedCalculation")
        public Double savedCalculation;

        /**
         * <p>The unit of the saved computation data.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("savedCalculationUnit")
        public String savedCalculationUnit;

        /**
         * <p>The amount of compute resources saved by using the automatic materialized view. Unit: CU hours.</p>
         * 
         * <strong>example:</strong>
         * <p>23.5</p>
         */
        @NameInMap("savedCu")
        public Double savedCu;

        /**
         * <p>The job computation time saved. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>4800</p>
         */
        @NameInMap("savedTime")
        public Double savedTime;

        /**
         * <p>The name of the schema to which the view belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("schema")
        public String schema;

        public static ListAutoMvByProjectResponseBodyDataAutoMvInfoList build(java.util.Map<String, ?> map) throws Exception {
            ListAutoMvByProjectResponseBodyDataAutoMvInfoList self = new ListAutoMvByProjectResponseBodyDataAutoMvInfoList();
            return TeaModel.build(map, self);
        }

        public ListAutoMvByProjectResponseBodyDataAutoMvInfoList setCostStorage(Double costStorage) {
            this.costStorage = costStorage;
            return this;
        }
        public Double getCostStorage() {
            return this.costStorage;
        }

        public ListAutoMvByProjectResponseBodyDataAutoMvInfoList setCostStorageUnit(String costStorageUnit) {
            this.costStorageUnit = costStorageUnit;
            return this;
        }
        public String getCostStorageUnit() {
            return this.costStorageUnit;
        }

        public ListAutoMvByProjectResponseBodyDataAutoMvInfoList setCount(Long count) {
            this.count = count;
            return this;
        }
        public Long getCount() {
            return this.count;
        }

        public ListAutoMvByProjectResponseBodyDataAutoMvInfoList setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListAutoMvByProjectResponseBodyDataAutoMvInfoList setMv(String mv) {
            this.mv = mv;
            return this;
        }
        public String getMv() {
            return this.mv;
        }

        public ListAutoMvByProjectResponseBodyDataAutoMvInfoList setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public ListAutoMvByProjectResponseBodyDataAutoMvInfoList setSavedCalculation(Double savedCalculation) {
            this.savedCalculation = savedCalculation;
            return this;
        }
        public Double getSavedCalculation() {
            return this.savedCalculation;
        }

        public ListAutoMvByProjectResponseBodyDataAutoMvInfoList setSavedCalculationUnit(String savedCalculationUnit) {
            this.savedCalculationUnit = savedCalculationUnit;
            return this;
        }
        public String getSavedCalculationUnit() {
            return this.savedCalculationUnit;
        }

        public ListAutoMvByProjectResponseBodyDataAutoMvInfoList setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        public ListAutoMvByProjectResponseBodyDataAutoMvInfoList setSavedTime(Double savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Double getSavedTime() {
            return this.savedTime;
        }

        public ListAutoMvByProjectResponseBodyDataAutoMvInfoList setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

    }

    public static class ListAutoMvByProjectResponseBodyData extends TeaModel {
        /**
         * <p>The benefit records of automatic materialized views that meet the query conditions.</p>
         */
        @NameInMap("autoMvInfoList")
        public java.util.List<ListAutoMvByProjectResponseBodyDataAutoMvInfoList> autoMvInfoList;

        /**
         * <p>The page number of the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Long pageNumber;

        /**
         * <p>The number of entries per page in the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The total number of records that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static ListAutoMvByProjectResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAutoMvByProjectResponseBodyData self = new ListAutoMvByProjectResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAutoMvByProjectResponseBodyData setAutoMvInfoList(java.util.List<ListAutoMvByProjectResponseBodyDataAutoMvInfoList> autoMvInfoList) {
            this.autoMvInfoList = autoMvInfoList;
            return this;
        }
        public java.util.List<ListAutoMvByProjectResponseBodyDataAutoMvInfoList> getAutoMvInfoList() {
            return this.autoMvInfoList;
        }

        public ListAutoMvByProjectResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListAutoMvByProjectResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListAutoMvByProjectResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
