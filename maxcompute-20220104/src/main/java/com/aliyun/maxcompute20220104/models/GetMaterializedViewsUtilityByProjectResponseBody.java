// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMaterializedViewsUtilityByProjectResponseBody extends TeaModel {
    /**
     * <p>The summary of the actual usage benefits of materialized views.</p>
     */
    @NameInMap("data")
    public GetMaterializedViewsUtilityByProjectResponseBodyData data;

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
     * <p>The unique identifier of the API request. You can provide this identifier to troubleshoot API call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetMaterializedViewsUtilityByProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMaterializedViewsUtilityByProjectResponseBody self = new GetMaterializedViewsUtilityByProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMaterializedViewsUtilityByProjectResponseBody setData(GetMaterializedViewsUtilityByProjectResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetMaterializedViewsUtilityByProjectResponseBodyData getData() {
        return this.data;
    }

    public GetMaterializedViewsUtilityByProjectResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetMaterializedViewsUtilityByProjectResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetMaterializedViewsUtilityByProjectResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetMaterializedViewsUtilityByProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetMaterializedViewsUtilityByProjectResponseBodyData extends TeaModel {
        /**
         * <p>The date when the benefits are calculated, in the yyyyMMdd format.</p>
         * 
         * <strong>example:</strong>
         * <p>20261120</p>
         */
        @NameInMap("ds")
        public String ds;

        /**
         * <p>The name of the MaxCompute project.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("projectName")
        public String projectName;

        /**
         * <p>The saved computing volume. For the unit, see savedCalculationUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("savedCalculation")
        public Double savedCalculation;

        /**
         * <p>The estimated computing cost based on the saved computing volume. For the currency, see savedCalculationPriceUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>1.5</p>
         */
        @NameInMap("savedCalculationPrice")
        public Double savedCalculationPrice;

        /**
         * <p>The currency of the saved computing cost. The server returns RMB or DOLLAR.</p>
         * 
         * <strong>example:</strong>
         * <p>RMB</p>
         */
        @NameInMap("savedCalculationPriceUnit")
        public String savedCalculationPriceUnit;

        /**
         * <p>The unit of the saved computing volume.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("savedCalculationUnit")
        public String savedCalculationUnit;

        /**
         * <p>The saved compute resource usage, in CU hours.</p>
         * 
         * <strong>example:</strong>
         * <p>14.5</p>
         */
        @NameInMap("savedCu")
        public Double savedCu;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("savedPrice")
        @Deprecated
        public Double savedPrice;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This API operation does not populate this field.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("savedPriceUnit")
        @Deprecated
        public String savedPriceUnit;

        /**
         * <p>The saved computing duration of jobs. For the unit, see savedTimeUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("savedTime")
        public Double savedTime;

        /**
         * <p>The unit of the saved computing duration. Valid values: s (seconds), m (minutes), h (hours), and d (days).</p>
         * 
         * <strong>example:</strong>
         * <p>m</p>
         */
        @NameInMap("savedTimeUnit")
        public String savedTimeUnit;

        /**
         * <p>The number of times the materialized view is used by jobs.</p>
         * 
         * <strong>example:</strong>
         * <p>36</p>
         */
        @NameInMap("usageNum")
        public Long usageNum;

        public static GetMaterializedViewsUtilityByProjectResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetMaterializedViewsUtilityByProjectResponseBodyData self = new GetMaterializedViewsUtilityByProjectResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetMaterializedViewsUtilityByProjectResponseBodyData setDs(String ds) {
            this.ds = ds;
            return this;
        }
        public String getDs() {
            return this.ds;
        }

        public GetMaterializedViewsUtilityByProjectResponseBodyData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetMaterializedViewsUtilityByProjectResponseBodyData setSavedCalculation(Double savedCalculation) {
            this.savedCalculation = savedCalculation;
            return this;
        }
        public Double getSavedCalculation() {
            return this.savedCalculation;
        }

        public GetMaterializedViewsUtilityByProjectResponseBodyData setSavedCalculationPrice(Double savedCalculationPrice) {
            this.savedCalculationPrice = savedCalculationPrice;
            return this;
        }
        public Double getSavedCalculationPrice() {
            return this.savedCalculationPrice;
        }

        public GetMaterializedViewsUtilityByProjectResponseBodyData setSavedCalculationPriceUnit(String savedCalculationPriceUnit) {
            this.savedCalculationPriceUnit = savedCalculationPriceUnit;
            return this;
        }
        public String getSavedCalculationPriceUnit() {
            return this.savedCalculationPriceUnit;
        }

        public GetMaterializedViewsUtilityByProjectResponseBodyData setSavedCalculationUnit(String savedCalculationUnit) {
            this.savedCalculationUnit = savedCalculationUnit;
            return this;
        }
        public String getSavedCalculationUnit() {
            return this.savedCalculationUnit;
        }

        public GetMaterializedViewsUtilityByProjectResponseBodyData setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        @Deprecated
        public GetMaterializedViewsUtilityByProjectResponseBodyData setSavedPrice(Double savedPrice) {
            this.savedPrice = savedPrice;
            return this;
        }
        public Double getSavedPrice() {
            return this.savedPrice;
        }

        @Deprecated
        public GetMaterializedViewsUtilityByProjectResponseBodyData setSavedPriceUnit(String savedPriceUnit) {
            this.savedPriceUnit = savedPriceUnit;
            return this;
        }
        public String getSavedPriceUnit() {
            return this.savedPriceUnit;
        }

        public GetMaterializedViewsUtilityByProjectResponseBodyData setSavedTime(Double savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Double getSavedTime() {
            return this.savedTime;
        }

        public GetMaterializedViewsUtilityByProjectResponseBodyData setSavedTimeUnit(String savedTimeUnit) {
            this.savedTimeUnit = savedTimeUnit;
            return this;
        }
        public String getSavedTimeUnit() {
            return this.savedTimeUnit;
        }

        public GetMaterializedViewsUtilityByProjectResponseBodyData setUsageNum(Long usageNum) {
            this.usageNum = usageNum;
            return this;
        }
        public Long getUsageNum() {
            return this.usageNum;
        }

    }

}
