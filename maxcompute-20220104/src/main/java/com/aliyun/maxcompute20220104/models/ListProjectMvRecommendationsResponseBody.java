// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListProjectMvRecommendationsResponseBody extends TeaModel {
    /**
     * <p>The recommendation list and pagination information for the specified project.</p>
     */
    @NameInMap("data")
    public ListProjectMvRecommendationsResponseBodyData data;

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
     * <p>The unique identifier of the API request. Provide this identifier when you troubleshoot call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListProjectMvRecommendationsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListProjectMvRecommendationsResponseBody self = new ListProjectMvRecommendationsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListProjectMvRecommendationsResponseBody setData(ListProjectMvRecommendationsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListProjectMvRecommendationsResponseBodyData getData() {
        return this.data;
    }

    public ListProjectMvRecommendationsResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListProjectMvRecommendationsResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListProjectMvRecommendationsResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListProjectMvRecommendationsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListProjectMvRecommendationsResponseBodyDataMvRecommendationList extends TeaModel {
        /**
         * <p>The summary of the recommended query.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarize sales by sales date</p>
         */
        @NameInMap("abstractInfo")
        public String abstractInfo;

        /**
         * <p>The estimated computation required to create the materialized view, calculated by multiplying the scan size by the complexity.</p>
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
         * <p>The identifier of the materialized view recommendation, which can be obtained from the recommendation list.</p>
         * 
         * <strong>example:</strong>
         * <p>a7b1d9e0f43c25a8</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>Indicates whether the materialized view corresponding to the recommendation has been created. This parameter is returned when a creation record exists.</p>
         */
        @NameInMap("isCreated")
        public Boolean isCreated;

        /**
         * <p>The recommendation level, which can be used for sorting.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("level")
        public Integer level;

        /**
         * <p>The project where the created materialized view is located. This parameter is returned when a creation record exists.</p>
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
         * <p>The estimated amount of data to be scanned when creating the recommended materialized view, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1073741824</p>
         */
        @NameInMap("scanSize")
        public Long scanSize;

        /**
         * <p>The recommendation score, which can be used for sorting.</p>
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

        public static ListProjectMvRecommendationsResponseBodyDataMvRecommendationList build(java.util.Map<String, ?> map) throws Exception {
            ListProjectMvRecommendationsResponseBodyDataMvRecommendationList self = new ListProjectMvRecommendationsResponseBodyDataMvRecommendationList();
            return TeaModel.build(map, self);
        }

        public ListProjectMvRecommendationsResponseBodyDataMvRecommendationList setAbstractInfo(String abstractInfo) {
            this.abstractInfo = abstractInfo;
            return this;
        }
        public String getAbstractInfo() {
            return this.abstractInfo;
        }

        public ListProjectMvRecommendationsResponseBodyDataMvRecommendationList setCalculations(Long calculations) {
            this.calculations = calculations;
            return this;
        }
        public Long getCalculations() {
            return this.calculations;
        }

        public ListProjectMvRecommendationsResponseBodyDataMvRecommendationList setComplexity(Double complexity) {
            this.complexity = complexity;
            return this;
        }
        public Double getComplexity() {
            return this.complexity;
        }

        public ListProjectMvRecommendationsResponseBodyDataMvRecommendationList setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListProjectMvRecommendationsResponseBodyDataMvRecommendationList setIsCreated(Boolean isCreated) {
            this.isCreated = isCreated;
            return this;
        }
        public Boolean getIsCreated() {
            return this.isCreated;
        }

        public ListProjectMvRecommendationsResponseBodyDataMvRecommendationList setLevel(Integer level) {
            this.level = level;
            return this;
        }
        public Integer getLevel() {
            return this.level;
        }

        public ListProjectMvRecommendationsResponseBodyDataMvRecommendationList setProjectLocated(String projectLocated) {
            this.projectLocated = projectLocated;
            return this;
        }
        public String getProjectLocated() {
            return this.projectLocated;
        }

        public ListProjectMvRecommendationsResponseBodyDataMvRecommendationList setProjects(java.util.List<String> projects) {
            this.projects = projects;
            return this;
        }
        public java.util.List<String> getProjects() {
            return this.projects;
        }

        public ListProjectMvRecommendationsResponseBodyDataMvRecommendationList setQuery(String query) {
            this.query = query;
            return this;
        }
        public String getQuery() {
            return this.query;
        }

        public ListProjectMvRecommendationsResponseBodyDataMvRecommendationList setRecommendDate(String recommendDate) {
            this.recommendDate = recommendDate;
            return this;
        }
        public String getRecommendDate() {
            return this.recommendDate;
        }

        public ListProjectMvRecommendationsResponseBodyDataMvRecommendationList setScanSize(Long scanSize) {
            this.scanSize = scanSize;
            return this;
        }
        public Long getScanSize() {
            return this.scanSize;
        }

        public ListProjectMvRecommendationsResponseBodyDataMvRecommendationList setScore(Long score) {
            this.score = score;
            return this;
        }
        public Long getScore() {
            return this.score;
        }

        public ListProjectMvRecommendationsResponseBodyDataMvRecommendationList setTables(java.util.List<String> tables) {
            this.tables = tables;
            return this;
        }
        public java.util.List<String> getTables() {
            return this.tables;
        }

        public ListProjectMvRecommendationsResponseBodyDataMvRecommendationList setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public ListProjectMvRecommendationsResponseBodyDataMvRecommendationList setTypes(java.util.List<String> types) {
            this.types = types;
            return this;
        }
        public java.util.List<String> getTypes() {
            return this.types;
        }

        public ListProjectMvRecommendationsResponseBodyDataMvRecommendationList setUsedInstanceCount(Long usedInstanceCount) {
            this.usedInstanceCount = usedInstanceCount;
            return this;
        }
        public Long getUsedInstanceCount() {
            return this.usedInstanceCount;
        }

    }

    public static class ListProjectMvRecommendationsResponseBodyData extends TeaModel {
        /**
         * <p>The materialized view recommendations that meet the query conditions.</p>
         */
        @NameInMap("mvRecommendationList")
        public java.util.List<ListProjectMvRecommendationsResponseBodyDataMvRecommendationList> mvRecommendationList;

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

        public static ListProjectMvRecommendationsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListProjectMvRecommendationsResponseBodyData self = new ListProjectMvRecommendationsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListProjectMvRecommendationsResponseBodyData setMvRecommendationList(java.util.List<ListProjectMvRecommendationsResponseBodyDataMvRecommendationList> mvRecommendationList) {
            this.mvRecommendationList = mvRecommendationList;
            return this;
        }
        public java.util.List<ListProjectMvRecommendationsResponseBodyDataMvRecommendationList> getMvRecommendationList() {
            return this.mvRecommendationList;
        }

        public ListProjectMvRecommendationsResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListProjectMvRecommendationsResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListProjectMvRecommendationsResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
