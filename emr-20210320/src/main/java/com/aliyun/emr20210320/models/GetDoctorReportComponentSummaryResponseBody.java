// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class GetDoctorReportComponentSummaryResponseBody extends TeaModel {
    /**
     * <p>The report content.</p>
     */
    @NameInMap("Data")
    public Data data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>DD6B1B2A-5837-5237-ABE4-FF0C8944****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetDoctorReportComponentSummaryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDoctorReportComponentSummaryResponseBody self = new GetDoctorReportComponentSummaryResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDoctorReportComponentSummaryResponseBody setData(Data data) {
        this.data = data;
        return this;
    }
    public Data getData() {
        return this.data;
    }

    public GetDoctorReportComponentSummaryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class Data extends TeaModel {
        /**
         * <p>The score.</p>
         * 
         * <strong>example:</strong>
         * <p>88</p>
         */
        @NameInMap("Score")
        public Integer score;

        /**
         * <p>The optimization suggestions.</p>
         * 
         * <strong>example:</strong>
         * <p>The compute health score is 88. The cluster is in a healthy state. Keep it up. 
         * Compute task scan
         * A total of 1,518 compute tasks in the cluster were scanned, including 209 unhealthy tasks, 596 subhealthy tasks, and 713 healthy tasks. 
         * Details:
         *        There are 1,518 Tez tasks with a weighted average score of 88. The memory usage accounts for 100.0% of the overall cluster, and the CPU usage accounts for 100.0% of the overall cluster. Among them, 209 tasks are unhealthy and 596 tasks are subhealthy.
         * You can click &quot;&quot;View Details&quot;&quot; in the task details list below to view specific issues and solutions. The &quot;&quot;Top 20 Low-Score Tasks by Memory Compute Time (GB*Sec)&quot;&quot; table is sorted by memory compute time. Since large tasks may have a greater impact on the overall cluster, prioritize them.
         * Low memory utilization
         * The overall memory utilization of the cluster is 47.8%, which is low. Compute resources are wasted. Prioritize optimizing the top tasks with high memory compute time and low memory utilization.
         * Among them, the average memory utilization of Tez jobs is 47.8%</p>
         */
        @NameInMap("Suggestion")
        public String suggestion;

        /**
         * <p>The report summary.</p>
         * 
         * <strong>example:</strong>
         * <p>[Compute Detection] The compute health score is 88. The health status is good. Keep up the good work.
         * Most tasks in the cluster remain healthy.
         * The cluster memory utilization is 47.8%, which is low</p>
         */
        @NameInMap("Summary")
        public String summary;

        public static Data build(java.util.Map<String, ?> map) throws Exception {
            Data self = new Data();
            return TeaModel.build(map, self);
        }

        public Data setScore(Integer score) {
            this.score = score;
            return this;
        }
        public Integer getScore() {
            return this.score;
        }

        public Data setSuggestion(String suggestion) {
            this.suggestion = suggestion;
            return this;
        }
        public String getSuggestion() {
            return this.suggestion;
        }

        public Data setSummary(String summary) {
            this.summary = summary;
            return this;
        }
        public String getSummary() {
            return this.summary;
        }

    }

}
