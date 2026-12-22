// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class ListDoctorReportsResponseBody extends TeaModel {
    /**
     * <p>The list of reports.</p>
     */
    @NameInMap("Data")
    public java.util.List<Data> data;

    /**
     * <p>The maximum number of records returned in the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token that indicates the position of the returned data.</p>
     * 
     * <strong>example:</strong>
     * <p>DD6B1B2A-5837-5237-ABE4-FF0C89568980</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>DD6B1B2A-5837-5237-ABE4-FF0C8944****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of records that meet the request conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListDoctorReportsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDoctorReportsResponseBody self = new ListDoctorReportsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDoctorReportsResponseBody setData(java.util.List<Data> data) {
        this.data = data;
        return this;
    }
    public java.util.List<Data> getData() {
        return this.data;
    }

    public ListDoctorReportsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListDoctorReportsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListDoctorReportsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListDoctorReportsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class SummaryReport extends TeaModel {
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
         * <h3> The compute health score is 88. The cluster is in a healthy state. Keep it up. </h3><ul><li><strong>Compute task scan</strong><ul><li>A total of 1,518 compute tasks in the cluster were scanned, including <span style=\"\"color: #D93026; \"\">209 tasks in an unhealthy state</span>, <span style=\"\"color: #F1A600; \"\">596 tasks in a sub-healthy state</span>, and <span style=\"\"color: #1E8E3E; \"\">713 tasks in a healthy state</span>. </ul><ul>Details:<li>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;There are 1,518 Tez tasks with a weighted average score of 88. The memory usage accounts for 100.0% of the overall cluster, and the CPU usage accounts for 100.0% of the overall cluster. Among them, 209 tasks are in an unhealthy state and 596 tasks are in a sub-healthy state.</li></ul><ul>You can click \"\"View Details\"\" in the task details list below to view specific issues and solutions. The \"\"Top 20 Low-score Tasks by Memory Compute Time (GB*Sec)\"\" table is sorted by memory compute time. Because large tasks may have a greater impact on the overall cluster, prioritize them.</ul><li><strong><span style=\"\"color: #D93026; \"\">Low memory utilization</span></strong><ul><li>The overall memory utilization of the cluster is 47.8%, which is relatively low. This indicates a waste of compute resources. Prioritize optimizing the top tasks that have large memory compute time and low memory utilization.</ul><ul><li>Among them, the average memory utilization of Tez jobs is 47.8%. </ul></ul>
         */
        @NameInMap("Suggestion")
        public String suggestion;

        /**
         * <p>The summary of the report.</p>
         * 
         * <strong>example:</strong>
         * <h4> [Compute Detection] The compute health score is 88, which indicates good health. Keep up the good work. </h4><p style=\"\"text-indent:2em\"\">Most tasks in the cluster remain in a healthy state. </p><p style=\"\"text-indent:2em\"\">The memory utilization of the cluster is 47.8%, which is relatively low. </p>
         */
        @NameInMap("Summary")
        public String summary;

        public static SummaryReport build(java.util.Map<String, ?> map) throws Exception {
            SummaryReport self = new SummaryReport();
            return TeaModel.build(map, self);
        }

        public SummaryReport setScore(Integer score) {
            this.score = score;
            return this;
        }
        public Integer getScore() {
            return this.score;
        }

        public SummaryReport setSuggestion(String suggestion) {
            this.suggestion = suggestion;
            return this;
        }
        public String getSuggestion() {
            return this.suggestion;
        }

        public SummaryReport setSummary(String summary) {
            this.summary = summary;
            return this;
        }
        public String getSummary() {
            return this.summary;
        }

    }

    public static class Data extends TeaModel {
        /**
         * <p>The list of component types.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;compute&quot;]</p>
         */
        @NameInMap("ComponentTypes")
        public java.util.List<String> componentTypes;

        /**
         * <p>The date of the report. The format is YYYY-MM-DD.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-06-29</p>
         */
        @NameInMap("DateTime")
        public String dateTime;

        /**
         * <p>The summary of the report.</p>
         */
        @NameInMap("SummaryReport")
        public SummaryReport summaryReport;

        public static Data build(java.util.Map<String, ?> map) throws Exception {
            Data self = new Data();
            return TeaModel.build(map, self);
        }

        public Data setComponentTypes(java.util.List<String> componentTypes) {
            this.componentTypes = componentTypes;
            return this;
        }
        public java.util.List<String> getComponentTypes() {
            return this.componentTypes;
        }

        public Data setDateTime(String dateTime) {
            this.dateTime = dateTime;
            return this;
        }
        public String getDateTime() {
            return this.dateTime;
        }

        public Data setSummaryReport(SummaryReport summaryReport) {
            this.summaryReport = summaryReport;
            return this;
        }
        public SummaryReport getSummaryReport() {
            return this.summaryReport;
        }

    }

}
