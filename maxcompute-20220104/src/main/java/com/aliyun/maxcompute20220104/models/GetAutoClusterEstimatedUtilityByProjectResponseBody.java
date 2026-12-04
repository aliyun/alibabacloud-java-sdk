// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterEstimatedUtilityByProjectResponseBody extends TeaModel {
    /**
     * <p>The query results for the estimated benefits of automatic clustering for the project.</p>
     */
    @NameInMap("data")
    public GetAutoClusterEstimatedUtilityByProjectResponseBodyData data;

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

    public static GetAutoClusterEstimatedUtilityByProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAutoClusterEstimatedUtilityByProjectResponseBody self = new GetAutoClusterEstimatedUtilityByProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAutoClusterEstimatedUtilityByProjectResponseBody setData(GetAutoClusterEstimatedUtilityByProjectResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAutoClusterEstimatedUtilityByProjectResponseBodyData getData() {
        return this.data;
    }

    public GetAutoClusterEstimatedUtilityByProjectResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetAutoClusterEstimatedUtilityByProjectResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetAutoClusterEstimatedUtilityByProjectResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetAutoClusterEstimatedUtilityByProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAutoClusterEstimatedUtilityByProjectResponseBodyData extends TeaModel {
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
         * <p>The total estimated volume of saved shuffle data for the job instances that meet the conditions, in GB.</p>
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

        public static GetAutoClusterEstimatedUtilityByProjectResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAutoClusterEstimatedUtilityByProjectResponseBodyData self = new GetAutoClusterEstimatedUtilityByProjectResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAutoClusterEstimatedUtilityByProjectResponseBodyData setBenefitJobCount(Long benefitJobCount) {
            this.benefitJobCount = benefitJobCount;
            return this;
        }
        public Long getBenefitJobCount() {
            return this.benefitJobCount;
        }

        @Deprecated
        public GetAutoClusterEstimatedUtilityByProjectResponseBodyData setCuUsage(Double cuUsage) {
            this.cuUsage = cuUsage;
            return this;
        }
        public Double getCuUsage() {
            return this.cuUsage;
        }

        public GetAutoClusterEstimatedUtilityByProjectResponseBodyData setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        @Deprecated
        public GetAutoClusterEstimatedUtilityByProjectResponseBodyData setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        public GetAutoClusterEstimatedUtilityByProjectResponseBodyData setSavedShuffle(Double savedShuffle) {
            this.savedShuffle = savedShuffle;
            return this;
        }
        public Double getSavedShuffle() {
            return this.savedShuffle;
        }

        @Deprecated
        public GetAutoClusterEstimatedUtilityByProjectResponseBodyData setSavedTime(Double savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Double getSavedTime() {
            return this.savedTime;
        }

    }

}
