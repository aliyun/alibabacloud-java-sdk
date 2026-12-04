// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterUtilityByProjectResponseBody extends TeaModel {
    /**
     * <p>The result of querying the actual benefits of auto-clustering for the project.</p>
     */
    @NameInMap("data")
    public GetAutoClusterUtilityByProjectResponseBodyData data;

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

    public static GetAutoClusterUtilityByProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAutoClusterUtilityByProjectResponseBody self = new GetAutoClusterUtilityByProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAutoClusterUtilityByProjectResponseBody setData(GetAutoClusterUtilityByProjectResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAutoClusterUtilityByProjectResponseBodyData getData() {
        return this.data;
    }

    public GetAutoClusterUtilityByProjectResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetAutoClusterUtilityByProjectResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetAutoClusterUtilityByProjectResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetAutoClusterUtilityByProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAutoClusterUtilityByProjectResponseBodyData extends TeaModel {
        /**
         * <p>The number of benefited jobs in the auto-clustering benefit statistics.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("benefitJobCount")
        public Long benefitJobCount;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>48.5</p>
         */
        @NameInMap("cuUsage")
        @Deprecated
        public Double cuUsage;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>20261014</p>
         */
        @NameInMap("date")
        @Deprecated
        public String date;

        /**
         * <p>The amount of computing resources saved by auto-clustering, in CU hours.</p>
         * 
         * <strong>example:</strong>
         * <p>12.5</p>
         */
        @NameInMap("savedCu")
        public Double savedCu;

        /**
         * <p>The amount of shuffle data saved by auto-clustering, in GB.</p>
         * 
         * <strong>example:</strong>
         * <p>9.75</p>
         */
        @NameInMap("savedShuffle")
        public Double savedShuffle;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>15.5</p>
         */
        @NameInMap("savedTime")
        @Deprecated
        public Double savedTime;

        public static GetAutoClusterUtilityByProjectResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAutoClusterUtilityByProjectResponseBodyData self = new GetAutoClusterUtilityByProjectResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAutoClusterUtilityByProjectResponseBodyData setBenefitJobCount(Long benefitJobCount) {
            this.benefitJobCount = benefitJobCount;
            return this;
        }
        public Long getBenefitJobCount() {
            return this.benefitJobCount;
        }

        @Deprecated
        public GetAutoClusterUtilityByProjectResponseBodyData setCuUsage(Double cuUsage) {
            this.cuUsage = cuUsage;
            return this;
        }
        public Double getCuUsage() {
            return this.cuUsage;
        }

        @Deprecated
        public GetAutoClusterUtilityByProjectResponseBodyData setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        public GetAutoClusterUtilityByProjectResponseBodyData setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        public GetAutoClusterUtilityByProjectResponseBodyData setSavedShuffle(Double savedShuffle) {
            this.savedShuffle = savedShuffle;
            return this;
        }
        public Double getSavedShuffle() {
            return this.savedShuffle;
        }

        @Deprecated
        public GetAutoClusterUtilityByProjectResponseBodyData setSavedTime(Double savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Double getSavedTime() {
            return this.savedTime;
        }

    }

}
