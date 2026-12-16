// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetPodContextLogsResponseBody extends TeaModel {
    /**
     * <p>The ID of the job.</p>
     * 
     * <strong>example:</strong>
     * <p>dlcxxxxxx</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The list of DLC job logs returned by this query.</p>
     */
    @NameInMap("Logs")
    public java.util.List<LogInfo> logs;

    /**
     * <p>The ID of the task node to which the log to be queried belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>dlcxxxxxx-master-0</p>
     */
    @NameInMap("PodId")
    public String podId;

    /**
     * <p>The ID of the request, which is used for diagnostics and troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetPodContextLogsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetPodContextLogsResponseBody self = new GetPodContextLogsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetPodContextLogsResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public GetPodContextLogsResponseBody setLogs(java.util.List<LogInfo> logs) {
        this.logs = logs;
        return this;
    }
    public java.util.List<LogInfo> getLogs() {
        return this.logs;
    }

    public GetPodContextLogsResponseBody setPodId(String podId) {
        this.podId = podId;
        return this;
    }
    public String getPodId() {
        return this.podId;
    }

    public GetPodContextLogsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
