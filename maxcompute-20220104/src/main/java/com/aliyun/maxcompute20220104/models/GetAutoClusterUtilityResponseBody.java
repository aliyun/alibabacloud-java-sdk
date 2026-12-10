// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterUtilityResponseBody extends TeaModel {
    /**
     * <p>The results of querying the actual benefits of automatic clustering for the tenant.</p>
     */
    @NameInMap("data")
    public GetAutoClusterUtilityResponseBodyData data;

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
     * <p>The unique identifier of the API request. Provide this identifier when you troubleshoot API call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetAutoClusterUtilityResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAutoClusterUtilityResponseBody self = new GetAutoClusterUtilityResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAutoClusterUtilityResponseBody setData(GetAutoClusterUtilityResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAutoClusterUtilityResponseBodyData getData() {
        return this.data;
    }

    public GetAutoClusterUtilityResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetAutoClusterUtilityResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetAutoClusterUtilityResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetAutoClusterUtilityResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAutoClusterUtilityResponseBodyData extends TeaModel {
        /**
         * <p>The number of jobs that benefited from automatic clustering.</p>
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
         * <p>The amount of computing resources saved by automatic clustering, in compute unit (CU) hours.</p>
         * 
         * <strong>example:</strong>
         * <p>12.5</p>
         */
        @NameInMap("savedCu")
        public Double savedCu;

        /**
         * <p>The volume of shuffle data saved by automatic clustering, in GB.</p>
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

        public static GetAutoClusterUtilityResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAutoClusterUtilityResponseBodyData self = new GetAutoClusterUtilityResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAutoClusterUtilityResponseBodyData setBenefitJobCount(Long benefitJobCount) {
            this.benefitJobCount = benefitJobCount;
            return this;
        }
        public Long getBenefitJobCount() {
            return this.benefitJobCount;
        }

        @Deprecated
        public GetAutoClusterUtilityResponseBodyData setCuUsage(Double cuUsage) {
            this.cuUsage = cuUsage;
            return this;
        }
        public Double getCuUsage() {
            return this.cuUsage;
        }

        @Deprecated
        public GetAutoClusterUtilityResponseBodyData setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        public GetAutoClusterUtilityResponseBodyData setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        public GetAutoClusterUtilityResponseBodyData setSavedShuffle(Double savedShuffle) {
            this.savedShuffle = savedShuffle;
            return this;
        }
        public Double getSavedShuffle() {
            return this.savedShuffle;
        }

        @Deprecated
        public GetAutoClusterUtilityResponseBodyData setSavedTime(Double savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Double getSavedTime() {
            return this.savedTime;
        }

    }

}
