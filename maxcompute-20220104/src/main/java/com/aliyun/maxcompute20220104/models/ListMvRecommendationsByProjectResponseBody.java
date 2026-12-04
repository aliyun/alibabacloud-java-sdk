// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListMvRecommendationsByProjectResponseBody extends TeaModel {
    /**
     * <p>The recommendation list and pagination information for the specified project.</p>
     */
    @NameInMap("data")
    public ListMvRecommendationsByProjectResponseBodyData data;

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

    public static ListMvRecommendationsByProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListMvRecommendationsByProjectResponseBody self = new ListMvRecommendationsByProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public ListMvRecommendationsByProjectResponseBody setData(ListMvRecommendationsByProjectResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListMvRecommendationsByProjectResponseBodyData getData() {
        return this.data;
    }

    public ListMvRecommendationsByProjectResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListMvRecommendationsByProjectResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListMvRecommendationsByProjectResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListMvRecommendationsByProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList extends TeaModel {
        /**
         * <p>The summary of the recommended query.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarize sales by sales date</p>
         */
        @NameInMap("abstractInfo")
        public String abstractInfo;

        /**
         * <p>The estimated computing resources required to create the materialized view. This value is calculated by multiplying the scan size by the complexity.</p>
         * 
         * <strong>example:</strong>
         * <p>1610612736</p>
         */
        @NameInMap("calculations")
        public Long calculations;

        /**
         * <p>The computational complexity coefficient of the recommended query.</p>
         * 
         * <strong>example:</strong>
         * <p>1.5</p>
         */
        @NameInMap("complexity")
        public Double complexity;

        /**
         * <p>The ID of the materialized view recommendation. You can obtain the ID from the recommendation list.</p>
         * 
         * <strong>example:</strong>
         * <p>a7b1d9e0f43c25a8</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>Indicates whether the materialized view corresponding to the recommendation has been created. This parameter is returned only when a creation record exists.</p>
         */
        @NameInMap("isCreated")
        public Boolean isCreated;

        /**
         * <p>The recommendation level. You can use this level for sorting.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("level")
        public Integer level;

        /**
         * <p>The project where the created materialized view resides. This parameter is returned only when a creation record exists.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("projectLocated")
        public String projectLocated;

        /**
         * <p>The list of projects involved in the recommendation.</p>
         */
        @NameInMap("projects")
        public java.util.List<String> projects;

        /**
         * <p>The query statement recommended for creating the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT sales_date, SUM(amount) AS amount FROM sales GROUP BY sales_date</p>
         */
        @NameInMap("query")
        public String query;

        /**
         * <p>The date of the recommendation analysis. The format is yyyyMMdd.</p>
         * 
         * <strong>example:</strong>
         * <p>20261120</p>
         */
        @NameInMap("recommendDate")
        public String recommendDate;

        /**
         * <p>The estimated amount of data to be scanned when the recommended materialized view is created. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1073741824</p>
         */
        @NameInMap("scanSize")
        public Long scanSize;

        /**
         * <p>The recommendation score. You can use this score for sorting.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("score")
        public Long score;

        /**
         * <p>The list of source tables involved in the recommended query.</p>
         */
        @NameInMap("tables")
        public java.util.List<String> tables;

        /**
         * <p>The ID of the MaxCompute tenant to which the recommendation belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        /**
         * <p>The list of operation types included in the recommended query.</p>
         */
        @NameInMap("types")
        public java.util.List<String> types;

        /**
         * <p>The estimated number of job instances that can benefit from the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("usedInstanceCount")
        public Long usedInstanceCount;

        public static ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList build(java.util.Map<String, ?> map) throws Exception {
            ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList self = new ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList();
            return TeaModel.build(map, self);
        }

        public ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList setAbstractInfo(String abstractInfo) {
            this.abstractInfo = abstractInfo;
            return this;
        }
        public String getAbstractInfo() {
            return this.abstractInfo;
        }

        public ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList setCalculations(Long calculations) {
            this.calculations = calculations;
            return this;
        }
        public Long getCalculations() {
            return this.calculations;
        }

        public ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList setComplexity(Double complexity) {
            this.complexity = complexity;
            return this;
        }
        public Double getComplexity() {
            return this.complexity;
        }

        public ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList setIsCreated(Boolean isCreated) {
            this.isCreated = isCreated;
            return this;
        }
        public Boolean getIsCreated() {
            return this.isCreated;
        }

        public ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList setLevel(Integer level) {
            this.level = level;
            return this;
        }
        public Integer getLevel() {
            return this.level;
        }

        public ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList setProjectLocated(String projectLocated) {
            this.projectLocated = projectLocated;
            return this;
        }
        public String getProjectLocated() {
            return this.projectLocated;
        }

        public ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList setProjects(java.util.List<String> projects) {
            this.projects = projects;
            return this;
        }
        public java.util.List<String> getProjects() {
            return this.projects;
        }

        public ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList setQuery(String query) {
            this.query = query;
            return this;
        }
        public String getQuery() {
            return this.query;
        }

        public ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList setRecommendDate(String recommendDate) {
            this.recommendDate = recommendDate;
            return this;
        }
        public String getRecommendDate() {
            return this.recommendDate;
        }

        public ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList setScanSize(Long scanSize) {
            this.scanSize = scanSize;
            return this;
        }
        public Long getScanSize() {
            return this.scanSize;
        }

        public ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList setScore(Long score) {
            this.score = score;
            return this;
        }
        public Long getScore() {
            return this.score;
        }

        public ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList setTables(java.util.List<String> tables) {
            this.tables = tables;
            return this;
        }
        public java.util.List<String> getTables() {
            return this.tables;
        }

        public ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList setTypes(java.util.List<String> types) {
            this.types = types;
            return this;
        }
        public java.util.List<String> getTypes() {
            return this.types;
        }

        public ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList setUsedInstanceCount(Long usedInstanceCount) {
            this.usedInstanceCount = usedInstanceCount;
            return this;
        }
        public Long getUsedInstanceCount() {
            return this.usedInstanceCount;
        }

    }

    public static class ListMvRecommendationsByProjectResponseBodyData extends TeaModel {
        /**
         * <p>The materialized view recommendations that meet the query conditions.</p>
         */
        @NameInMap("mvRecommendationList")
        public java.util.List<ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList> mvRecommendationList;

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
         * <p>The total number of records that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static ListMvRecommendationsByProjectResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListMvRecommendationsByProjectResponseBodyData self = new ListMvRecommendationsByProjectResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListMvRecommendationsByProjectResponseBodyData setMvRecommendationList(java.util.List<ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList> mvRecommendationList) {
            this.mvRecommendationList = mvRecommendationList;
            return this;
        }
        public java.util.List<ListMvRecommendationsByProjectResponseBodyDataMvRecommendationList> getMvRecommendationList() {
            return this.mvRecommendationList;
        }

        public ListMvRecommendationsByProjectResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListMvRecommendationsByProjectResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListMvRecommendationsByProjectResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
