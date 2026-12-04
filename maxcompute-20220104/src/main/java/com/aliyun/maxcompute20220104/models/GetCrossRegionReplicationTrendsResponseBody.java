// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetCrossRegionReplicationTrendsResponseBody extends TeaModel {
    /**
     * <p>The query result, which contains a list of daily cross-region replication trends.</p>
     */
    @NameInMap("data")
    public GetCrossRegionReplicationTrendsResponseBodyData data;

    /**
     * <p>The error code returned when the request fails. If the date is not a valid yyyy-MM-dd date, ILLEGAL_ARGUMENT is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>ILLEGAL_ARGUMENT</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>startDate must be a valid date in yyyy-MM-dd format</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the request. The value is 200 if the query is successful, or 400 if the date format is invalid.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the request. You can provide this value for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetCrossRegionReplicationTrendsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCrossRegionReplicationTrendsResponseBody self = new GetCrossRegionReplicationTrendsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCrossRegionReplicationTrendsResponseBody setData(GetCrossRegionReplicationTrendsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetCrossRegionReplicationTrendsResponseBodyData getData() {
        return this.data;
    }

    public GetCrossRegionReplicationTrendsResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetCrossRegionReplicationTrendsResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetCrossRegionReplicationTrendsResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetCrossRegionReplicationTrendsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetCrossRegionReplicationTrendsResponseBodyDataCrossRegionReplicationTrends extends TeaModel {
        /**
         * <p>The statistical date to which the trend record belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-04T00:00:00.000+08:00</p>
         */
        @NameInMap("dateTime")
        public String dateTime;

        /**
         * <p>The name of the MaxCompute project that serves as the replication source.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("projectName")
        public String projectName;

        /**
         * <p>The amount of replicated data in the backup region on the statistical date.</p>
         * 
         * <strong>example:</strong>
         * <p>524288</p>
         */
        @NameInMap("replicatedDataSize")
        public Long replicatedDataSize;

        /**
         * <p>The cross-region replication traffic corresponding to the trend record. If no transmission record is matched for the day within the query range, 0 is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>131072</p>
         */
        @NameInMap("replicationFlowSize")
        public Long replicationFlowSize;

        /**
         * <p>The total data volume of the source project on the statistical date.</p>
         * 
         * <strong>example:</strong>
         * <p>1048576</p>
         */
        @NameInMap("totalDataSize")
        public Long totalDataSize;

        public static GetCrossRegionReplicationTrendsResponseBodyDataCrossRegionReplicationTrends build(java.util.Map<String, ?> map) throws Exception {
            GetCrossRegionReplicationTrendsResponseBodyDataCrossRegionReplicationTrends self = new GetCrossRegionReplicationTrendsResponseBodyDataCrossRegionReplicationTrends();
            return TeaModel.build(map, self);
        }

        public GetCrossRegionReplicationTrendsResponseBodyDataCrossRegionReplicationTrends setDateTime(String dateTime) {
            this.dateTime = dateTime;
            return this;
        }
        public String getDateTime() {
            return this.dateTime;
        }

        public GetCrossRegionReplicationTrendsResponseBodyDataCrossRegionReplicationTrends setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetCrossRegionReplicationTrendsResponseBodyDataCrossRegionReplicationTrends setReplicatedDataSize(Long replicatedDataSize) {
            this.replicatedDataSize = replicatedDataSize;
            return this;
        }
        public Long getReplicatedDataSize() {
            return this.replicatedDataSize;
        }

        public GetCrossRegionReplicationTrendsResponseBodyDataCrossRegionReplicationTrends setReplicationFlowSize(Long replicationFlowSize) {
            this.replicationFlowSize = replicationFlowSize;
            return this;
        }
        public Long getReplicationFlowSize() {
            return this.replicationFlowSize;
        }

        public GetCrossRegionReplicationTrendsResponseBodyDataCrossRegionReplicationTrends setTotalDataSize(Long totalDataSize) {
            this.totalDataSize = totalDataSize;
            return this;
        }
        public Long getTotalDataSize() {
            return this.totalDataSize;
        }

    }

    public static class GetCrossRegionReplicationTrendsResponseBodyData extends TeaModel {
        /**
         * <p>The list of cross-region replication trend records. If no matching replication tasks exist, the list is empty.</p>
         */
        @NameInMap("crossRegionReplicationTrends")
        public java.util.List<GetCrossRegionReplicationTrendsResponseBodyDataCrossRegionReplicationTrends> crossRegionReplicationTrends;

        public static GetCrossRegionReplicationTrendsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetCrossRegionReplicationTrendsResponseBodyData self = new GetCrossRegionReplicationTrendsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetCrossRegionReplicationTrendsResponseBodyData setCrossRegionReplicationTrends(java.util.List<GetCrossRegionReplicationTrendsResponseBodyDataCrossRegionReplicationTrends> crossRegionReplicationTrends) {
            this.crossRegionReplicationTrends = crossRegionReplicationTrends;
            return this;
        }
        public java.util.List<GetCrossRegionReplicationTrendsResponseBodyDataCrossRegionReplicationTrends> getCrossRegionReplicationTrends() {
            return this.crossRegionReplicationTrends;
        }

    }

}
