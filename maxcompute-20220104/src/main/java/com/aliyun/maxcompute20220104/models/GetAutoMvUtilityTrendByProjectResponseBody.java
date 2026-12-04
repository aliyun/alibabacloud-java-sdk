// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoMvUtilityTrendByProjectResponseBody extends TeaModel {
    /**
     * <p>The metric time series and related projects.</p>
     */
    @NameInMap("data")
    public GetAutoMvUtilityTrendByProjectResponseBodyData data;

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

    public static GetAutoMvUtilityTrendByProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAutoMvUtilityTrendByProjectResponseBody self = new GetAutoMvUtilityTrendByProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAutoMvUtilityTrendByProjectResponseBody setData(GetAutoMvUtilityTrendByProjectResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAutoMvUtilityTrendByProjectResponseBodyData getData() {
        return this.data;
    }

    public GetAutoMvUtilityTrendByProjectResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetAutoMvUtilityTrendByProjectResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetAutoMvUtilityTrendByProjectResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetAutoMvUtilityTrendByProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAutoMvUtilityTrendByProjectResponseBodyData extends TeaModel {
        /**
         * <p>The mapping of metrics aggregated by day. The key is the UNIX timestamp in seconds for the statistical day, and the value is the daily metric or cumulative value.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;1767225600&quot;:12}</p>
         */
        @NameInMap("data")
        public java.util.Map<String, Double> data;

        /**
         * <p>Indicates whether cumulative display is selected for the request. For costStorage, daily values are always returned.</p>
         */
        @NameInMap("isAccumulate")
        public Boolean isAccumulate;

        /**
         * <p>The list of projects. A tenant-level query returns the ranking of projects related to the metrics. If a specific project is specified, only that project is returned.</p>
         */
        @NameInMap("projects")
        public java.util.List<String> projects;

        /**
         * <p>The trend metric used for the query.</p>
         * 
         * <strong>example:</strong>
         * <p>count</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The unit of the metric value. Capacity units are used for compute and storage volumes, and currency is used for costs. This field may be omitted for other metrics.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("unit")
        public String unit;

        public static GetAutoMvUtilityTrendByProjectResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAutoMvUtilityTrendByProjectResponseBodyData self = new GetAutoMvUtilityTrendByProjectResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAutoMvUtilityTrendByProjectResponseBodyData setData(java.util.Map<String, Double> data) {
            this.data = data;
            return this;
        }
        public java.util.Map<String, Double> getData() {
            return this.data;
        }

        public GetAutoMvUtilityTrendByProjectResponseBodyData setIsAccumulate(Boolean isAccumulate) {
            this.isAccumulate = isAccumulate;
            return this;
        }
        public Boolean getIsAccumulate() {
            return this.isAccumulate;
        }

        public GetAutoMvUtilityTrendByProjectResponseBodyData setProjects(java.util.List<String> projects) {
            this.projects = projects;
            return this;
        }
        public java.util.List<String> getProjects() {
            return this.projects;
        }

        public GetAutoMvUtilityTrendByProjectResponseBodyData setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetAutoMvUtilityTrendByProjectResponseBodyData setUnit(String unit) {
            this.unit = unit;
            return this;
        }
        public String getUnit() {
            return this.unit;
        }

    }

}
