// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetMontageJobResponseBody extends TeaModel {
    /**
     * <p>The intelligent video montage task information.</p>
     */
    @NameInMap("MontageJob")
    public GetMontageJobResponseBodyMontageJob montageJob;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>07F3****BD42</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetMontageJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMontageJobResponseBody self = new GetMontageJobResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMontageJobResponseBody setMontageJob(GetMontageJobResponseBodyMontageJob montageJob) {
        this.montageJob = montageJob;
        return this;
    }
    public GetMontageJobResponseBodyMontageJob getMontageJob() {
        return this.montageJob;
    }

    public GetMontageJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetMontageJobResponseBodyMontageJob extends TeaModel {
        /**
         * <p>The ID of the parent montage task.</p>
         * 
         * <strong>example:</strong>
         * <p>montage_7a91****b5c6</p>
         */
        @NameInMap("JobId")
        public String jobId;

        /**
         * <p>The ID of the editing project.</p>
         * 
         * <strong>example:</strong>
         * <p>6f2d****42aa</p>
         */
        @NameInMap("ProjectId")
        public String projectId;

        /**
         * <p>The list of final videos. The value is a JSON array string that contains fields such as Url, MediaId, and Duration. The duration is measured in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;MediaId&quot;:&quot;92e2****23d2&quot;,&quot;Url&quot;:&quot;<a href="https://example.com/montage/output.mp4%22,%22Duration%22:30%7D%5D">https://example.com/montage/output.mp4&quot;,&quot;Duration&quot;:30}]</a></p>
         */
        @NameInMap("ResultUrls")
        public String resultUrls;

        /**
         * <p>The current stage of the task. Valid values: ShotsScript, MaterialSupplement, EditAssemble, and Completed.</p>
         * 
         * <strong>example:</strong>
         * <p>Completed</p>
         */
        @NameInMap("Stage")
        public String stage;

        /**
         * <p>The status of the task. Valid values: Queued, Running, Succeeded, and Failed.</p>
         * 
         * <strong>example:</strong>
         * <p>Succeeded</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The list of timelines returned when only timelines are output. The value is a JSON array string that contains fields such as TimelineId and DownloadURL.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;TimelineId&quot;:&quot;92c5****20ab&quot;,&quot;DownloadURL&quot;:&quot;<a href="https://example.com/montage/timeline.json%22%7D%5D">https://example.com/montage/timeline.json&quot;}]</a></p>
         */
        @NameInMap("Timelines")
        public String timelines;

        public static GetMontageJobResponseBodyMontageJob build(java.util.Map<String, ?> map) throws Exception {
            GetMontageJobResponseBodyMontageJob self = new GetMontageJobResponseBodyMontageJob();
            return TeaModel.build(map, self);
        }

        public GetMontageJobResponseBodyMontageJob setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public GetMontageJobResponseBodyMontageJob setProjectId(String projectId) {
            this.projectId = projectId;
            return this;
        }
        public String getProjectId() {
            return this.projectId;
        }

        public GetMontageJobResponseBodyMontageJob setResultUrls(String resultUrls) {
            this.resultUrls = resultUrls;
            return this;
        }
        public String getResultUrls() {
            return this.resultUrls;
        }

        public GetMontageJobResponseBodyMontageJob setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

        public GetMontageJobResponseBodyMontageJob setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetMontageJobResponseBodyMontageJob setTimelines(String timelines) {
            this.timelines = timelines;
            return this;
        }
        public String getTimelines() {
            return this.timelines;
        }

    }

}
