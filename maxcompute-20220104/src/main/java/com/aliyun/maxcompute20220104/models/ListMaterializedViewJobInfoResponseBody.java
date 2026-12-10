// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListMaterializedViewJobInfoResponseBody extends TeaModel {
    /**
     * <p>The details and pagination information of materialized view jobs.</p>
     */
    @NameInMap("data")
    public ListMaterializedViewJobInfoResponseBodyData data;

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
     * <p>The unique identifier of the API request. Provide this identifier when troubleshooting API call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListMaterializedViewJobInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListMaterializedViewJobInfoResponseBody self = new ListMaterializedViewJobInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public ListMaterializedViewJobInfoResponseBody setData(ListMaterializedViewJobInfoResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListMaterializedViewJobInfoResponseBodyData getData() {
        return this.data;
    }

    public ListMaterializedViewJobInfoResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListMaterializedViewJobInfoResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListMaterializedViewJobInfoResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListMaterializedViewJobInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList extends TeaModel {
        /**
         * <p>The computation volume consumed by the job, which is calculated by multiplying the scanned data volume by the complexity.</p>
         * 
         * <strong>example:</strong>
         * <p>5368709120</p>
         */
        @NameInMap("costCalculation")
        public Long costCalculation;

        /**
         * <p>The amount of compute resources consumed by the job, in CU hours.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("costCu")
        public Double costCu;

        /**
         * <p>The running duration of the job, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>420</p>
         */
        @NameInMap("costTime")
        public Long costTime;

        /**
         * <p>The node ID in the external scheduling system. This field can be omitted if no scheduling node is associated.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678</p>
         */
        @NameInMap("extNodeId")
        public String extNodeId;

        /**
         * <p>The project ID in the external scheduling system. This field can be omitted if no scheduling project is associated.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("extProjectId")
        public String extProjectId;

        /**
         * <p>The task ID in the external scheduling system. This field can be omitted if no scheduling task is associated.</p>
         * 
         * <strong>example:</strong>
         * <p>87654321</p>
         */
        @NameInMap("extTaskId")
        public String extTaskId;

        /**
         * <p>The ID of the job instance that uses the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>20261120000000000g1a2b3c4</p>
         */
        @NameInMap("instId")
        public String instId;

        /**
         * <p>The name of the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>mv_sales_daily</p>
         */
        @NameInMap("mvName")
        public String mvName;

        /**
         * <p>The name of the MaxCompute project.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("mvProject")
        public String mvProject;

        /**
         * <p>The name of the schema to which the materialized view belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("mvSchema")
        public String mvSchema;

        /**
         * <p>The project to which the job instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The computation volume saved by using the materialized view, which is calculated by multiplying the scanned data volume by the complexity.</p>
         * 
         * <strong>example:</strong>
         * <p>1073741824</p>
         */
        @NameInMap("savedCalculation")
        public Long savedCalculation;

        /**
         * <p>The amount of compute resources saved by using the view, in CU hours.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("savedCu")
        public Double savedCu;

        /**
         * <p>The job running duration saved by using the materialized view, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("savedTime")
        public Long savedTime;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("tenantId")
        @Deprecated
        public String tenantId;

        public static ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList build(java.util.Map<String, ?> map) throws Exception {
            ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList self = new ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList();
            return TeaModel.build(map, self);
        }

        public ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList setCostCalculation(Long costCalculation) {
            this.costCalculation = costCalculation;
            return this;
        }
        public Long getCostCalculation() {
            return this.costCalculation;
        }

        public ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList setCostCu(Double costCu) {
            this.costCu = costCu;
            return this;
        }
        public Double getCostCu() {
            return this.costCu;
        }

        public ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList setCostTime(Long costTime) {
            this.costTime = costTime;
            return this;
        }
        public Long getCostTime() {
            return this.costTime;
        }

        public ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList setExtNodeId(String extNodeId) {
            this.extNodeId = extNodeId;
            return this;
        }
        public String getExtNodeId() {
            return this.extNodeId;
        }

        public ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList setExtProjectId(String extProjectId) {
            this.extProjectId = extProjectId;
            return this;
        }
        public String getExtProjectId() {
            return this.extProjectId;
        }

        public ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList setExtTaskId(String extTaskId) {
            this.extTaskId = extTaskId;
            return this;
        }
        public String getExtTaskId() {
            return this.extTaskId;
        }

        public ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList setInstId(String instId) {
            this.instId = instId;
            return this;
        }
        public String getInstId() {
            return this.instId;
        }

        public ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList setMvName(String mvName) {
            this.mvName = mvName;
            return this;
        }
        public String getMvName() {
            return this.mvName;
        }

        public ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList setMvProject(String mvProject) {
            this.mvProject = mvProject;
            return this;
        }
        public String getMvProject() {
            return this.mvProject;
        }

        public ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList setMvSchema(String mvSchema) {
            this.mvSchema = mvSchema;
            return this;
        }
        public String getMvSchema() {
            return this.mvSchema;
        }

        public ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList setSavedCalculation(Long savedCalculation) {
            this.savedCalculation = savedCalculation;
            return this;
        }
        public Long getSavedCalculation() {
            return this.savedCalculation;
        }

        public ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        public ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList setSavedTime(Long savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Long getSavedTime() {
            return this.savedTime;
        }

        @Deprecated
        public ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

    }

    public static class ListMaterializedViewJobInfoResponseBodyData extends TeaModel {
        /**
         * <p>The jobs that use the materialized view and the associated benefits.</p>
         */
        @NameInMap("materializedViewJobInfoList")
        public java.util.List<ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList> materializedViewJobInfoList;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Long pageNumber;

        /**
         * <p>The current number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The total number of records that meet the specified conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static ListMaterializedViewJobInfoResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListMaterializedViewJobInfoResponseBodyData self = new ListMaterializedViewJobInfoResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListMaterializedViewJobInfoResponseBodyData setMaterializedViewJobInfoList(java.util.List<ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList> materializedViewJobInfoList) {
            this.materializedViewJobInfoList = materializedViewJobInfoList;
            return this;
        }
        public java.util.List<ListMaterializedViewJobInfoResponseBodyDataMaterializedViewJobInfoList> getMaterializedViewJobInfoList() {
            return this.materializedViewJobInfoList;
        }

        public ListMaterializedViewJobInfoResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListMaterializedViewJobInfoResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListMaterializedViewJobInfoResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
