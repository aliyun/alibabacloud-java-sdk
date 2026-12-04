// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoClusterInfoByProjectResponseBody extends TeaModel {
    /**
     * <p>The results of listing tables that have actual benefit records of auto-clustering in the project.</p>
     */
    @NameInMap("data")
    public ListAutoClusterInfoByProjectResponseBodyData data;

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
     * <p>The unique identifier of the API request. You can provide this identifier when you troubleshoot call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListAutoClusterInfoByProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAutoClusterInfoByProjectResponseBody self = new ListAutoClusterInfoByProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAutoClusterInfoByProjectResponseBody setData(ListAutoClusterInfoByProjectResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListAutoClusterInfoByProjectResponseBodyData getData() {
        return this.data;
    }

    public ListAutoClusterInfoByProjectResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListAutoClusterInfoByProjectResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListAutoClusterInfoByProjectResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListAutoClusterInfoByProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList extends TeaModel {
        /**
         * <p>The number of jobs that benefit from auto-clustering in the benefit statistics.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("benefitJobCount")
        public Integer benefitJobCount;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>64</p>
         */
        @NameInMap("bucketNum")
        @Deprecated
        public Long bucketNum;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field.</p>
         */
        @NameInMap("clusterKey")
        @Deprecated
        public java.util.List<String> clusterKey;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>hash</p>
         */
        @NameInMap("clusterType")
        @Deprecated
        public String clusterType;

        /**
         * <p>The date when the clustering configuration of the table was last adjusted. The format is yyyyMMdd.</p>
         * 
         * <strong>example:</strong>
         * <p>20251123</p>
         */
        @NameInMap("date")
        public String date;

        /**
         * <p>The name of the MaxCompute project.</p>
         * 
         * <strong>example:</strong>
         * <p>analytics_prod</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The amount of computing resources saved by auto-clustering, in CU hours.</p>
         * 
         * <strong>example:</strong>
         * <p>12.5</p>
         */
        @NameInMap("savedCu")
        public Double savedCu;

        /**
         * <p>The amount of shuffle data saved by auto-clustering, in GB.</p>
         * 
         * <strong>example:</strong>
         * <p>9.75</p>
         */
        @NameInMap("savedShuffle")
        public Double savedShuffle;

        /**
         * <p>The job execution time saved by auto-clustering, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>18.25</p>
         */
        @NameInMap("savedTime")
        public Double savedTime;

        /**
         * <p>The name of the schema to which the table belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        @NameInMap("schema")
        public String schema;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("score")
        @Deprecated
        public Integer score;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field.</p>
         */
        @NameInMap("sortKey")
        @Deprecated
        public java.util.List<String> sortKey;

        /**
         * <p>The name of the MaxCompute table.</p>
         * 
         * <strong>example:</strong>
         * <p>order_detail</p>
         */
        @NameInMap("table")
        public String table;

        public static ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList build(java.util.Map<String, ?> map) throws Exception {
            ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList self = new ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList();
            return TeaModel.build(map, self);
        }

        public ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList setBenefitJobCount(Integer benefitJobCount) {
            this.benefitJobCount = benefitJobCount;
            return this;
        }
        public Integer getBenefitJobCount() {
            return this.benefitJobCount;
        }

        @Deprecated
        public ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList setBucketNum(Long bucketNum) {
            this.bucketNum = bucketNum;
            return this;
        }
        public Long getBucketNum() {
            return this.bucketNum;
        }

        @Deprecated
        public ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList setClusterKey(java.util.List<String> clusterKey) {
            this.clusterKey = clusterKey;
            return this;
        }
        public java.util.List<String> getClusterKey() {
            return this.clusterKey;
        }

        @Deprecated
        public ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList setClusterType(String clusterType) {
            this.clusterType = clusterType;
            return this;
        }
        public String getClusterType() {
            return this.clusterType;
        }

        public ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        public ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        public ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList setSavedShuffle(Double savedShuffle) {
            this.savedShuffle = savedShuffle;
            return this;
        }
        public Double getSavedShuffle() {
            return this.savedShuffle;
        }

        public ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList setSavedTime(Double savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Double getSavedTime() {
            return this.savedTime;
        }

        public ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

        @Deprecated
        public ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList setScore(Integer score) {
            this.score = score;
            return this;
        }
        public Integer getScore() {
            return this.score;
        }

        @Deprecated
        public ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList setSortKey(java.util.List<String> sortKey) {
            this.sortKey = sortKey;
            return this;
        }
        public java.util.List<String> getSortKey() {
            return this.sortKey;
        }

        public ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

    }

    public static class ListAutoClusterInfoByProjectResponseBodyData extends TeaModel {
        /**
         * <p>The list of auto-clustering records on the current page.</p>
         */
        @NameInMap("autoClusterList")
        public java.util.List<ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList> autoClusterList;

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Long pageNumber;

        /**
         * <p>The number of entries per page. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The total number of records that match the current query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>32</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static ListAutoClusterInfoByProjectResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAutoClusterInfoByProjectResponseBodyData self = new ListAutoClusterInfoByProjectResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAutoClusterInfoByProjectResponseBodyData setAutoClusterList(java.util.List<ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList> autoClusterList) {
            this.autoClusterList = autoClusterList;
            return this;
        }
        public java.util.List<ListAutoClusterInfoByProjectResponseBodyDataAutoClusterList> getAutoClusterList() {
            return this.autoClusterList;
        }

        public ListAutoClusterInfoByProjectResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListAutoClusterInfoByProjectResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListAutoClusterInfoByProjectResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
