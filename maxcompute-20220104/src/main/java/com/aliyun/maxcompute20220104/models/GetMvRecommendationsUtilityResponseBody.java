// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMvRecommendationsUtilityResponseBody extends TeaModel {
    /**
     * <p>The job and compute volume statistics for materialized view recommendations.</p>
     */
    @NameInMap("data")
    public GetMvRecommendationsUtilityResponseBodyData data;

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
     * <p>The unique identifier of the API request. Provide this identifier when troubleshooting issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetMvRecommendationsUtilityResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMvRecommendationsUtilityResponseBody self = new GetMvRecommendationsUtilityResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMvRecommendationsUtilityResponseBody setData(GetMvRecommendationsUtilityResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetMvRecommendationsUtilityResponseBodyData getData() {
        return this.data;
    }

    public GetMvRecommendationsUtilityResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetMvRecommendationsUtilityResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetMvRecommendationsUtilityResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetMvRecommendationsUtilityResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetMvRecommendationsUtilityResponseBodyData extends TeaModel {
        /**
         * <p>The proportion of the compute volume of potentially benefiting jobs. Valid values: 0 to 1.</p>
         * 
         * <strong>example:</strong>
         * <p>0.25</p>
         */
        @NameInMap("calculationRate")
        public Double calculationRate;

        /**
         * <p>The proportion of CU hours consumed by potentially benefiting jobs. Valid values: 0 to 1.</p>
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
         * <p>The compute volume of potentially benefiting jobs. For the unit, see effectedCalculationUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("effectedCalculation")
        public Double effectedCalculation;

        /**
         * <p>The unit of the compute volume for potentially benefiting jobs.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("effectedCalculationUnit")
        public String effectedCalculationUnit;

        /**
         * <p>The compute resource usage consumed by potentially benefiting jobs, in CU hours.</p>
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
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This field is not populated for tenant-level summaries.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("projectName")
        @Deprecated
        public String projectName;

        /**
         * <p>The compute volume of jobs within the statistical scope. For the unit, see totalCalculationUnit.</p>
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
         * <p>The number of job instances within the statistical scope.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("totalInstanceCount")
        public Long totalInstanceCount;

        public static GetMvRecommendationsUtilityResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetMvRecommendationsUtilityResponseBodyData self = new GetMvRecommendationsUtilityResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetMvRecommendationsUtilityResponseBodyData setCalculationRate(Double calculationRate) {
            this.calculationRate = calculationRate;
            return this;
        }
        public Double getCalculationRate() {
            return this.calculationRate;
        }

        public GetMvRecommendationsUtilityResponseBodyData setCostCuRate(Double costCuRate) {
            this.costCuRate = costCuRate;
            return this;
        }
        public Double getCostCuRate() {
            return this.costCuRate;
        }

        public GetMvRecommendationsUtilityResponseBodyData setCseTotalCalculation(Double cseTotalCalculation) {
            this.cseTotalCalculation = cseTotalCalculation;
            return this;
        }
        public Double getCseTotalCalculation() {
            return this.cseTotalCalculation;
        }

        public GetMvRecommendationsUtilityResponseBodyData setCseTotalCalculationUnit(String cseTotalCalculationUnit) {
            this.cseTotalCalculationUnit = cseTotalCalculationUnit;
            return this;
        }
        public String getCseTotalCalculationUnit() {
            return this.cseTotalCalculationUnit;
        }

        public GetMvRecommendationsUtilityResponseBodyData setDs(String ds) {
            this.ds = ds;
            return this;
        }
        public String getDs() {
            return this.ds;
        }

        public GetMvRecommendationsUtilityResponseBodyData setEffectedCalculation(Double effectedCalculation) {
            this.effectedCalculation = effectedCalculation;
            return this;
        }
        public Double getEffectedCalculation() {
            return this.effectedCalculation;
        }

        public GetMvRecommendationsUtilityResponseBodyData setEffectedCalculationUnit(String effectedCalculationUnit) {
            this.effectedCalculationUnit = effectedCalculationUnit;
            return this;
        }
        public String getEffectedCalculationUnit() {
            return this.effectedCalculationUnit;
        }

        public GetMvRecommendationsUtilityResponseBodyData setEffectedCostCu(Double effectedCostCu) {
            this.effectedCostCu = effectedCostCu;
            return this;
        }
        public Double getEffectedCostCu() {
            return this.effectedCostCu;
        }

        public GetMvRecommendationsUtilityResponseBodyData setEffectedInstanceCount(Long effectedInstanceCount) {
            this.effectedInstanceCount = effectedInstanceCount;
            return this;
        }
        public Long getEffectedInstanceCount() {
            return this.effectedInstanceCount;
        }

        @Deprecated
        public GetMvRecommendationsUtilityResponseBodyData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetMvRecommendationsUtilityResponseBodyData setTotalCalculation(Double totalCalculation) {
            this.totalCalculation = totalCalculation;
            return this;
        }
        public Double getTotalCalculation() {
            return this.totalCalculation;
        }

        public GetMvRecommendationsUtilityResponseBodyData setTotalCalculationUnit(String totalCalculationUnit) {
            this.totalCalculationUnit = totalCalculationUnit;
            return this;
        }
        public String getTotalCalculationUnit() {
            return this.totalCalculationUnit;
        }

        public GetMvRecommendationsUtilityResponseBodyData setTotalCostCu(Double totalCostCu) {
            this.totalCostCu = totalCostCu;
            return this;
        }
        public Double getTotalCostCu() {
            return this.totalCostCu;
        }

        public GetMvRecommendationsUtilityResponseBodyData setTotalInstanceCount(Long totalInstanceCount) {
            this.totalInstanceCount = totalInstanceCount;
            return this;
        }
        public Long getTotalInstanceCount() {
            return this.totalInstanceCount;
        }

    }

}
