// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitAIAppJobResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the history is pending write-back.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("HistoryPending")
    public Boolean historyPending;

    /**
     * <p>The task ID.</p>
     * 
     * <strong>example:</strong>
     * <p>68ca759e798b40b4903b255*******</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p><strong><strong><strong>11-DB8D-4A9A-875B-275798</strong></strong></strong></p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The node run record identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>job-example</p>
     */
    @NameInMap("RunId")
    public String runId;

    public static SubmitAIAppJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitAIAppJobResponseBody self = new SubmitAIAppJobResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitAIAppJobResponseBody setHistoryPending(Boolean historyPending) {
        this.historyPending = historyPending;
        return this;
    }
    public Boolean getHistoryPending() {
        return this.historyPending;
    }

    public SubmitAIAppJobResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public SubmitAIAppJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SubmitAIAppJobResponseBody setRunId(String runId) {
        this.runId = runId;
        return this;
    }
    public String getRunId() {
        return this.runId;
    }

}
