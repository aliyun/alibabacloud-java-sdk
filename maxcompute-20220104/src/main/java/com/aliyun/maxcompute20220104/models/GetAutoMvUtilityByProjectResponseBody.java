// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoMvUtilityByProjectResponseBody extends TeaModel {
    /**
     * <p>The benefit summary of automatic materialized views within the specified range.</p>
     */
    @NameInMap("data")
    public GetAutoMvUtilityByProjectResponseBodyData data;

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

    public static GetAutoMvUtilityByProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAutoMvUtilityByProjectResponseBody self = new GetAutoMvUtilityByProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAutoMvUtilityByProjectResponseBody setData(GetAutoMvUtilityByProjectResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAutoMvUtilityByProjectResponseBodyData getData() {
        return this.data;
    }

    public GetAutoMvUtilityByProjectResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetAutoMvUtilityByProjectResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetAutoMvUtilityByProjectResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetAutoMvUtilityByProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAutoMvUtilityByProjectResponseBodyData extends TeaModel {
        /**
         * <p>The number of times automatic materialized views are used to accelerate jobs.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("count")
        public Long count;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This field is not populated for range summaries.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("date")
        @Deprecated
        public String date;

        /**
         * <p>The amount of compute data saved. The unit is specified by savedCalculationUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>180</p>
         */
        @NameInMap("savedCalculation")
        public Double savedCalculation;

        /**
         * <p>The compute costs saved. The currency is specified by savedCalculationPriceUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("savedCalculationPrice")
        public Double savedCalculationPrice;

        /**
         * <p>The currency of the saved compute costs.</p>
         * 
         * <strong>example:</strong>
         * <p>RMB</p>
         */
        @NameInMap("savedCalculationPriceUnit")
        public String savedCalculationPriceUnit;

        /**
         * <p>The unit of the saved compute data.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("savedCalculationUnit")
        public String savedCalculationUnit;

        /**
         * <p>The amount of compute resources saved by automatic materialized views, in CU hours.</p>
         * 
         * <strong>example:</strong>
         * <p>23.5</p>
         */
        @NameInMap("savedCu")
        public Double savedCu;

        /**
         * <p>The job compute time saved, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>4800</p>
         */
        @NameInMap("savedTime")
        public Double savedTime;

        /**
         * <p>The average storage occupied during the statistical period. The unit is specified by usedStorageUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("usedStorage")
        public Double usedStorage;

        /**
         * <p>The unit of the average storage usage.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("usedStorageUnit")
        public String usedStorageUnit;

        public static GetAutoMvUtilityByProjectResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAutoMvUtilityByProjectResponseBodyData self = new GetAutoMvUtilityByProjectResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAutoMvUtilityByProjectResponseBodyData setCount(Long count) {
            this.count = count;
            return this;
        }
        public Long getCount() {
            return this.count;
        }

        @Deprecated
        public GetAutoMvUtilityByProjectResponseBodyData setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        public GetAutoMvUtilityByProjectResponseBodyData setSavedCalculation(Double savedCalculation) {
            this.savedCalculation = savedCalculation;
            return this;
        }
        public Double getSavedCalculation() {
            return this.savedCalculation;
        }

        public GetAutoMvUtilityByProjectResponseBodyData setSavedCalculationPrice(Double savedCalculationPrice) {
            this.savedCalculationPrice = savedCalculationPrice;
            return this;
        }
        public Double getSavedCalculationPrice() {
            return this.savedCalculationPrice;
        }

        public GetAutoMvUtilityByProjectResponseBodyData setSavedCalculationPriceUnit(String savedCalculationPriceUnit) {
            this.savedCalculationPriceUnit = savedCalculationPriceUnit;
            return this;
        }
        public String getSavedCalculationPriceUnit() {
            return this.savedCalculationPriceUnit;
        }

        public GetAutoMvUtilityByProjectResponseBodyData setSavedCalculationUnit(String savedCalculationUnit) {
            this.savedCalculationUnit = savedCalculationUnit;
            return this;
        }
        public String getSavedCalculationUnit() {
            return this.savedCalculationUnit;
        }

        public GetAutoMvUtilityByProjectResponseBodyData setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        public GetAutoMvUtilityByProjectResponseBodyData setSavedTime(Double savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Double getSavedTime() {
            return this.savedTime;
        }

        public GetAutoMvUtilityByProjectResponseBodyData setUsedStorage(Double usedStorage) {
            this.usedStorage = usedStorage;
            return this;
        }
        public Double getUsedStorage() {
            return this.usedStorage;
        }

        public GetAutoMvUtilityByProjectResponseBodyData setUsedStorageUnit(String usedStorageUnit) {
            this.usedStorageUnit = usedStorageUnit;
            return this;
        }
        public String getUsedStorageUnit() {
            return this.usedStorageUnit;
        }

    }

}
