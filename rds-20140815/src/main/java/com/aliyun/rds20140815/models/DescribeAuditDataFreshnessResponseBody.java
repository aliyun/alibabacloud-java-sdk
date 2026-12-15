// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeAuditDataFreshnessResponseBody extends TeaModel {
    /**
     * <p>The data integrity information.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Status&quot;:&quot;READY&quot;,&quot;CompleteThrough&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;LatestEventTime&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;IngestionLagSeconds&quot;:1}</p>
     */
    @NameInMap("DataCompleteness")
    public DescribeAuditDataFreshnessResponseBodyDataCompleteness dataCompleteness;

    /**
     * <p>The time of the last check.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T00:00:00Z</p>
     */
    @NameInMap("LastCheckedTime")
    public String lastCheckedTime;

    /**
     * <p>The time of the last successful data lake ingestion.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T00:00:00Z</p>
     */
    @NameInMap("LastSuccessfulIngestionTime")
    public String lastSuccessfulIngestionTime;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-0000-0000-000000000000</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeAuditDataFreshnessResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeAuditDataFreshnessResponseBody self = new DescribeAuditDataFreshnessResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeAuditDataFreshnessResponseBody setDataCompleteness(DescribeAuditDataFreshnessResponseBodyDataCompleteness dataCompleteness) {
        this.dataCompleteness = dataCompleteness;
        return this;
    }
    public DescribeAuditDataFreshnessResponseBodyDataCompleteness getDataCompleteness() {
        return this.dataCompleteness;
    }

    public DescribeAuditDataFreshnessResponseBody setLastCheckedTime(String lastCheckedTime) {
        this.lastCheckedTime = lastCheckedTime;
        return this;
    }
    public String getLastCheckedTime() {
        return this.lastCheckedTime;
    }

    public DescribeAuditDataFreshnessResponseBody setLastSuccessfulIngestionTime(String lastSuccessfulIngestionTime) {
        this.lastSuccessfulIngestionTime = lastSuccessfulIngestionTime;
        return this;
    }
    public String getLastSuccessfulIngestionTime() {
        return this.lastSuccessfulIngestionTime;
    }

    public DescribeAuditDataFreshnessResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeAuditDataFreshnessResponseBodyDataCompleteness extends TeaModel {
        /**
         * <p>The data completeness end time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("CompleteThrough")
        public String completeThrough;

        /**
         * <p>The data lake ingestion latency, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("IngestionLagSeconds")
        public Long ingestionLagSeconds;

        /**
         * <p>The latest event time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        @NameInMap("LatestEventTime")
        public String latestEventTime;

        /**
         * <p>The completeness status.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeAuditDataFreshnessResponseBodyDataCompleteness build(java.util.Map<String, ?> map) throws Exception {
            DescribeAuditDataFreshnessResponseBodyDataCompleteness self = new DescribeAuditDataFreshnessResponseBodyDataCompleteness();
            return TeaModel.build(map, self);
        }

        public DescribeAuditDataFreshnessResponseBodyDataCompleteness setCompleteThrough(String completeThrough) {
            this.completeThrough = completeThrough;
            return this;
        }
        public String getCompleteThrough() {
            return this.completeThrough;
        }

        public DescribeAuditDataFreshnessResponseBodyDataCompleteness setIngestionLagSeconds(Long ingestionLagSeconds) {
            this.ingestionLagSeconds = ingestionLagSeconds;
            return this;
        }
        public Long getIngestionLagSeconds() {
            return this.ingestionLagSeconds;
        }

        public DescribeAuditDataFreshnessResponseBodyDataCompleteness setLatestEventTime(String latestEventTime) {
            this.latestEventTime = latestEventTime;
            return this;
        }
        public String getLatestEventTime() {
            return this.latestEventTime;
        }

        public DescribeAuditDataFreshnessResponseBodyDataCompleteness setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
