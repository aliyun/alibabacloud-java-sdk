// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMaterializedViewsUtilityResponseBody extends TeaModel {
    /**
     * <p>The summary results of materialized view benefits.</p>
     */
    @NameInMap("data")
    public GetMaterializedViewsUtilityResponseBodyData data;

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

    public static GetMaterializedViewsUtilityResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMaterializedViewsUtilityResponseBody self = new GetMaterializedViewsUtilityResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMaterializedViewsUtilityResponseBody setData(GetMaterializedViewsUtilityResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetMaterializedViewsUtilityResponseBodyData getData() {
        return this.data;
    }

    public GetMaterializedViewsUtilityResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetMaterializedViewsUtilityResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetMaterializedViewsUtilityResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetMaterializedViewsUtilityResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetMaterializedViewsUtilityResponseBodyData extends TeaModel {
        /**
         * <p>The date of benefit statistics, in the yyyyMMdd format.</p>
         * 
         * <strong>example:</strong>
         * <p>20261124</p>
         */
        @NameInMap("ds")
        public String ds;

        /**
         * <p><strong>[Deprecated]</strong> A single project name is not populated during summarization.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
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
         * <p>The estimated computing costs based on the saved computing volume. For the currency, see savedCalculationPriceUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>1.5</p>
         */
        @NameInMap("savedCalculationPrice")
        public Double savedCalculationPrice;

        /**
         * <p>The currency of the estimated saved computing costs. Valid values:</p>
         * <ul>
         * <li>RMB: Chinese yuan.</li>
         * <li>DOLLAR: US dollar.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>RMB</p>
         */
        @NameInMap("savedCalculationPriceUnit")
        public String savedCalculationPriceUnit;

        /**
         * <p>The unit of the computing volume. Valid values: B, KB, MB, GB, TB, and PB.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("savedCalculationUnit")
        public String savedCalculationUnit;

        /**
         * <p>The saved usage of compute resources, in CU hours.</p>
         * 
         * <strong>example:</strong>
         * <p>14.5</p>
         */
        @NameInMap("savedCu")
        public Double savedCu;

        /**
         * <p><strong>[Deprecated]</strong> The backend does not populate this field. For the estimated saved computing costs, see savedCalculationPrice.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("savedPrice")
        public Double savedPrice;

        /**
         * <p><strong>[Deprecated]</strong> The backend does not populate this field. For the currency, see savedCalculationPriceUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("savedPriceUnit")
        public String savedPriceUnit;

        /**
         * <p>The saved computing duration of jobs. For the unit, see savedTimeUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>35</p>
         */
        @NameInMap("savedTime")
        public Double savedTime;

        /**
         * <p>The duration unit. Valid values:</p>
         * <ul>
         * <li>s: seconds.</li>
         * <li>m: minutes.</li>
         * <li>h: hours.</li>
         * <li>d: days.</li>
         * </ul>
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

        public static GetMaterializedViewsUtilityResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetMaterializedViewsUtilityResponseBodyData self = new GetMaterializedViewsUtilityResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetMaterializedViewsUtilityResponseBodyData setDs(String ds) {
            this.ds = ds;
            return this;
        }
        public String getDs() {
            return this.ds;
        }

        public GetMaterializedViewsUtilityResponseBodyData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetMaterializedViewsUtilityResponseBodyData setSavedCalculation(Double savedCalculation) {
            this.savedCalculation = savedCalculation;
            return this;
        }
        public Double getSavedCalculation() {
            return this.savedCalculation;
        }

        public GetMaterializedViewsUtilityResponseBodyData setSavedCalculationPrice(Double savedCalculationPrice) {
            this.savedCalculationPrice = savedCalculationPrice;
            return this;
        }
        public Double getSavedCalculationPrice() {
            return this.savedCalculationPrice;
        }

        public GetMaterializedViewsUtilityResponseBodyData setSavedCalculationPriceUnit(String savedCalculationPriceUnit) {
            this.savedCalculationPriceUnit = savedCalculationPriceUnit;
            return this;
        }
        public String getSavedCalculationPriceUnit() {
            return this.savedCalculationPriceUnit;
        }

        public GetMaterializedViewsUtilityResponseBodyData setSavedCalculationUnit(String savedCalculationUnit) {
            this.savedCalculationUnit = savedCalculationUnit;
            return this;
        }
        public String getSavedCalculationUnit() {
            return this.savedCalculationUnit;
        }

        public GetMaterializedViewsUtilityResponseBodyData setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        public GetMaterializedViewsUtilityResponseBodyData setSavedPrice(Double savedPrice) {
            this.savedPrice = savedPrice;
            return this;
        }
        public Double getSavedPrice() {
            return this.savedPrice;
        }

        public GetMaterializedViewsUtilityResponseBodyData setSavedPriceUnit(String savedPriceUnit) {
            this.savedPriceUnit = savedPriceUnit;
            return this;
        }
        public String getSavedPriceUnit() {
            return this.savedPriceUnit;
        }

        public GetMaterializedViewsUtilityResponseBodyData setSavedTime(Double savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Double getSavedTime() {
            return this.savedTime;
        }

        public GetMaterializedViewsUtilityResponseBodyData setSavedTimeUnit(String savedTimeUnit) {
            this.savedTimeUnit = savedTimeUnit;
            return this;
        }
        public String getSavedTimeUnit() {
            return this.savedTimeUnit;
        }

        public GetMaterializedViewsUtilityResponseBodyData setUsageNum(Long usageNum) {
            this.usageNum = usageNum;
            return this;
        }
        public Long getUsageNum() {
            return this.usageNum;
        }

    }

}
