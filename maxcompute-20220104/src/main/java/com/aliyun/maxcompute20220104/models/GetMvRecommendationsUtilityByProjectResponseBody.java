// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMvRecommendationsUtilityByProjectResponseBody extends TeaModel {
    /**
     * <p>The job and compute volume statistics for materialized view recommendations.</p>
     */
    @NameInMap("data")
    public GetMvRecommendationsUtilityByProjectResponseBodyData data;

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

    public static GetMvRecommendationsUtilityByProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMvRecommendationsUtilityByProjectResponseBody self = new GetMvRecommendationsUtilityByProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMvRecommendationsUtilityByProjectResponseBody setData(GetMvRecommendationsUtilityByProjectResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetMvRecommendationsUtilityByProjectResponseBodyData getData() {
        return this.data;
    }

    public GetMvRecommendationsUtilityByProjectResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetMvRecommendationsUtilityByProjectResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetMvRecommendationsUtilityByProjectResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetMvRecommendationsUtilityByProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetMvRecommendationsUtilityByProjectResponseBodyData extends TeaModel {
        /**
         * <p>The proportion of the compute volume of jobs that may benefit. Valid values: 0 to 1.</p>
         * 
         * <strong>example:</strong>
         * <p>0.25</p>
         */
        @NameInMap("calculationRate")
        public Double calculationRate;

        /**
         * <p>The proportion of CU hours consumed by jobs that may benefit. Valid values: 0 to 1.</p>
         * 
         * <strong>example:</strong>
         * <p>0.25</p>
         */
        @NameInMap("costCuRate")
        public Double costCuRate;

        /**
         * <p>The estimated compute volume required to create all recommended materialized views. For the unit, see cseTotalCalculationUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("cseTotalCalculation")
        public Double cseTotalCalculation;

        /**
         * <p>The unit of the estimated compute volume for creating all recommended views.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("cseTotalCalculationUnit")
        public String cseTotalCalculationUnit;

        /**
         * <p>The date of the recommendation statistics, in the yyyyMMdd format.</p>
         * 
         * <strong>example:</strong>
         * <p>20261120</p>
         */
        @NameInMap("ds")
        public String ds;

        /**
         * <p>The compute volume of jobs that may benefit. For the unit, see effectedCalculationUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("effectedCalculation")
        public Double effectedCalculation;

        /**
         * <p>The unit of the compute volume for jobs that may benefit.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("effectedCalculationUnit")
        public String effectedCalculationUnit;

        /**
         * <p>The compute resource usage consumed by jobs that may benefit, in CU hours.</p>
         * 
         * <strong>example:</strong>
         * <p>125</p>
         */
        @NameInMap("effectedCostCu")
        public Double effectedCostCu;

        /**
         * <p>The number of job instances that may benefit from materialized view recommendations.</p>
         * 
         * <strong>example:</strong>
         * <p>25</p>
         */
        @NameInMap("effectedInstanceCount")
        public Long effectedInstanceCount;

        /**
         * <p>The name of the MaxCompute project.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("projectName")
        public String projectName;

        /**
         * <p>The compute volume of jobs within the statistics scope. For the unit, see totalCalculationUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("totalCalculation")
        public Double totalCalculation;

        /**
         * <p>The unit of the total compute volume.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("totalCalculationUnit")
        public String totalCalculationUnit;

        /**
         * <p>The compute resource usage consumed by jobs, in CU hours.</p>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        @NameInMap("totalCostCu")
        public Double totalCostCu;

        /**
         * <p>The number of job instances within the statistics scope.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("totalInstanceCount")
        public Long totalInstanceCount;

        public static GetMvRecommendationsUtilityByProjectResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetMvRecommendationsUtilityByProjectResponseBodyData self = new GetMvRecommendationsUtilityByProjectResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetMvRecommendationsUtilityByProjectResponseBodyData setCalculationRate(Double calculationRate) {
            this.calculationRate = calculationRate;
            return this;
        }
        public Double getCalculationRate() {
            return this.calculationRate;
        }

        public GetMvRecommendationsUtilityByProjectResponseBodyData setCostCuRate(Double costCuRate) {
            this.costCuRate = costCuRate;
            return this;
        }
        public Double getCostCuRate() {
            return this.costCuRate;
        }

        public GetMvRecommendationsUtilityByProjectResponseBodyData setCseTotalCalculation(Double cseTotalCalculation) {
            this.cseTotalCalculation = cseTotalCalculation;
            return this;
        }
        public Double getCseTotalCalculation() {
            return this.cseTotalCalculation;
        }

        public GetMvRecommendationsUtilityByProjectResponseBodyData setCseTotalCalculationUnit(String cseTotalCalculationUnit) {
            this.cseTotalCalculationUnit = cseTotalCalculationUnit;
            return this;
        }
        public String getCseTotalCalculationUnit() {
            return this.cseTotalCalculationUnit;
        }

        public GetMvRecommendationsUtilityByProjectResponseBodyData setDs(String ds) {
            this.ds = ds;
            return this;
        }
        public String getDs() {
            return this.ds;
        }

        public GetMvRecommendationsUtilityByProjectResponseBodyData setEffectedCalculation(Double effectedCalculation) {
            this.effectedCalculation = effectedCalculation;
            return this;
        }
        public Double getEffectedCalculation() {
            return this.effectedCalculation;
        }

        public GetMvRecommendationsUtilityByProjectResponseBodyData setEffectedCalculationUnit(String effectedCalculationUnit) {
            this.effectedCalculationUnit = effectedCalculationUnit;
            return this;
        }
        public String getEffectedCalculationUnit() {
            return this.effectedCalculationUnit;
        }

        public GetMvRecommendationsUtilityByProjectResponseBodyData setEffectedCostCu(Double effectedCostCu) {
            this.effectedCostCu = effectedCostCu;
            return this;
        }
        public Double getEffectedCostCu() {
            return this.effectedCostCu;
        }

        public GetMvRecommendationsUtilityByProjectResponseBodyData setEffectedInstanceCount(Long effectedInstanceCount) {
            this.effectedInstanceCount = effectedInstanceCount;
            return this;
        }
        public Long getEffectedInstanceCount() {
            return this.effectedInstanceCount;
        }

        public GetMvRecommendationsUtilityByProjectResponseBodyData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetMvRecommendationsUtilityByProjectResponseBodyData setTotalCalculation(Double totalCalculation) {
            this.totalCalculation = totalCalculation;
            return this;
        }
        public Double getTotalCalculation() {
            return this.totalCalculation;
        }

        public GetMvRecommendationsUtilityByProjectResponseBodyData setTotalCalculationUnit(String totalCalculationUnit) {
            this.totalCalculationUnit = totalCalculationUnit;
            return this;
        }
        public String getTotalCalculationUnit() {
            return this.totalCalculationUnit;
        }

        public GetMvRecommendationsUtilityByProjectResponseBodyData setTotalCostCu(Double totalCostCu) {
            this.totalCostCu = totalCostCu;
            return this;
        }
        public Double getTotalCostCu() {
            return this.totalCostCu;
        }

        public GetMvRecommendationsUtilityByProjectResponseBodyData setTotalInstanceCount(Long totalInstanceCount) {
            this.totalInstanceCount = totalInstanceCount;
            return this;
        }
        public Long getTotalInstanceCount() {
            return this.totalInstanceCount;
        }

    }

}
