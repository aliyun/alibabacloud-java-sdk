// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterEstimatedUtilityResponseBody extends TeaModel {
    /**
     * <p>The result of the query on the estimated benefits of auto-clustering for the tenant.</p>
     */
    @NameInMap("data")
    public GetAutoClusterEstimatedUtilityResponseBodyData data;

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

    public static GetAutoClusterEstimatedUtilityResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAutoClusterEstimatedUtilityResponseBody self = new GetAutoClusterEstimatedUtilityResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAutoClusterEstimatedUtilityResponseBody setData(GetAutoClusterEstimatedUtilityResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAutoClusterEstimatedUtilityResponseBodyData getData() {
        return this.data;
    }

    public GetAutoClusterEstimatedUtilityResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetAutoClusterEstimatedUtilityResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetAutoClusterEstimatedUtilityResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetAutoClusterEstimatedUtilityResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAutoClusterEstimatedUtilityResponseBodyData extends TeaModel {
        /**
         * <p>The number of job instances that meet the current conditions and are estimated to benefit from clustering optimization.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("benefitJobCount")
        public Long benefitJobCount;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>48.5</p>
         */
        @NameInMap("cuUsage")
        @Deprecated
        public Double cuUsage;

        /**
         * <p>The actual date of the analysis batch used to aggregate the estimated benefits, in the yyyyMMdd format.</p>
         * 
         * <strong>example:</strong>
         * <p>20251123</p>
         */
        @NameInMap("date")
        public String date;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>8.5</p>
         */
        @NameInMap("savedCu")
        @Deprecated
        public Double savedCu;

        /**
         * <p>The total estimated volume of shuffle data that can be saved by the eligible job instances, in GB.</p>
         * 
         * <strong>example:</strong>
         * <p>9.75</p>
         */
        @NameInMap("savedShuffle")
        public Double savedShuffle;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>15.5</p>
         */
        @NameInMap("savedTime")
        @Deprecated
        public Double savedTime;

        public static GetAutoClusterEstimatedUtilityResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAutoClusterEstimatedUtilityResponseBodyData self = new GetAutoClusterEstimatedUtilityResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAutoClusterEstimatedUtilityResponseBodyData setBenefitJobCount(Long benefitJobCount) {
            this.benefitJobCount = benefitJobCount;
            return this;
        }
        public Long getBenefitJobCount() {
            return this.benefitJobCount;
        }

        @Deprecated
        public GetAutoClusterEstimatedUtilityResponseBodyData setCuUsage(Double cuUsage) {
            this.cuUsage = cuUsage;
            return this;
        }
        public Double getCuUsage() {
            return this.cuUsage;
        }

        public GetAutoClusterEstimatedUtilityResponseBodyData setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        @Deprecated
        public GetAutoClusterEstimatedUtilityResponseBodyData setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        public GetAutoClusterEstimatedUtilityResponseBodyData setSavedShuffle(Double savedShuffle) {
            this.savedShuffle = savedShuffle;
            return this;
        }
        public Double getSavedShuffle() {
            return this.savedShuffle;
        }

        @Deprecated
        public GetAutoClusterEstimatedUtilityResponseBodyData setSavedTime(Double savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Double getSavedTime() {
            return this.savedTime;
        }

    }

}
