// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetVideoRemakeRenderJobResponseBody extends TeaModel {
    /**
     * <p>The job details. The results are returned incrementally as the job progresses through stages. Artifacts that are not yet generated may be empty.</p>
     */
    @NameInMap("Job")
    public GetVideoRemakeRenderJobResponseBodyJob job;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>12345678-1234-4321-ABCD-123456789012</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetVideoRemakeRenderJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetVideoRemakeRenderJobResponseBody self = new GetVideoRemakeRenderJobResponseBody();
        return TeaModel.build(map, self);
    }

    public GetVideoRemakeRenderJobResponseBody setJob(GetVideoRemakeRenderJobResponseBodyJob job) {
        this.job = job;
        return this;
    }
    public GetVideoRemakeRenderJobResponseBodyJob getJob() {
        return this.job;
    }

    public GetVideoRemakeRenderJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetVideoRemakeRenderJobResponseBodyJobJobResultOutput extends TeaModel {
        /**
         * <p>The ID of the online editing project. You can use this ID to perform secondary editing on the rendered video. This field may be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>8239345231244512***</p>
         */
        @NameInMap("EditingProjectId")
        public String editingProjectId;

        /**
         * <p>The voiceover language of the rendered video.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        @NameInMap("Language")
        public String language;

        /**
         * <p>The download URL of the rendered video.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://xxxx.mp4">https://xxxx.mp4</a></p>
         */
        @NameInMap("MediaUrl")
        public String mediaUrl;

        public static GetVideoRemakeRenderJobResponseBodyJobJobResultOutput build(java.util.Map<String, ?> map) throws Exception {
            GetVideoRemakeRenderJobResponseBodyJobJobResultOutput self = new GetVideoRemakeRenderJobResponseBodyJobJobResultOutput();
            return TeaModel.build(map, self);
        }

        public GetVideoRemakeRenderJobResponseBodyJobJobResultOutput setEditingProjectId(String editingProjectId) {
            this.editingProjectId = editingProjectId;
            return this;
        }
        public String getEditingProjectId() {
            return this.editingProjectId;
        }

        public GetVideoRemakeRenderJobResponseBodyJobJobResultOutput setLanguage(String language) {
            this.language = language;
            return this;
        }
        public String getLanguage() {
            return this.language;
        }

        public GetVideoRemakeRenderJobResponseBodyJobJobResultOutput setMediaUrl(String mediaUrl) {
            this.mediaUrl = mediaUrl;
            return this;
        }
        public String getMediaUrl() {
            return this.mediaUrl;
        }

    }

    public static class GetVideoRemakeRenderJobResponseBodyJobJobResult extends TeaModel {
        /**
         * <p>The download URL of the JSON file for the content comprehension result.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example-bucket.oss-cn-shanghai.aliyuncs.com/comprehension-result.json">https://example-bucket.oss-cn-shanghai.aliyuncs.com/comprehension-result.json</a></p>
         */
        @NameInMap("ComprehensionResult")
        public String comprehensionResult;

        /**
         * <p>The rendered video result. This field is empty if no valid video is generated.</p>
         */
        @NameInMap("Output")
        public GetVideoRemakeRenderJobResponseBodyJobJobResultOutput output;

        /**
         * <p>The download URL of the JSON file for the creative script.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/creative-script.json">https://example.com/creative-script.json</a></p>
         */
        @NameInMap("ScriptResult")
        public String scriptResult;

        public static GetVideoRemakeRenderJobResponseBodyJobJobResult build(java.util.Map<String, ?> map) throws Exception {
            GetVideoRemakeRenderJobResponseBodyJobJobResult self = new GetVideoRemakeRenderJobResponseBodyJobJobResult();
            return TeaModel.build(map, self);
        }

        public GetVideoRemakeRenderJobResponseBodyJobJobResult setComprehensionResult(String comprehensionResult) {
            this.comprehensionResult = comprehensionResult;
            return this;
        }
        public String getComprehensionResult() {
            return this.comprehensionResult;
        }

        public GetVideoRemakeRenderJobResponseBodyJobJobResult setOutput(GetVideoRemakeRenderJobResponseBodyJobJobResultOutput output) {
            this.output = output;
            return this;
        }
        public GetVideoRemakeRenderJobResponseBodyJobJobResultOutput getOutput() {
            return this.output;
        }

        public GetVideoRemakeRenderJobResponseBodyJobJobResult setScriptResult(String scriptResult) {
            this.scriptResult = scriptResult;
            return this;
        }
        public String getScriptResult() {
            return this.scriptResult;
        }

    }

    public static class GetVideoRemakeRenderJobResponseBodyJob extends TeaModel {
        /**
         * <p>The error code. This field is empty if the job is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidMediaDuration</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The error message. This field is empty if the job is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>Video remake preparing failed</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The ID of the viral video remake job.</p>
         * 
         * <strong>example:</strong>
         * <p>0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("JobId")
        public String jobId;

        /**
         * <p>The task result of the node, which includes partially or fully generated artifacts. Artifacts that are not yet generated are empty.</p>
         */
        @NameInMap("JobResult")
        public GetVideoRemakeRenderJobResponseBodyJobJobResult jobResult;

        /**
         * <p>The remake type specified when the job was submitted. Valid values: structure-remake (structure remake) and element-remake (element remake).</p>
         * 
         * <strong>example:</strong>
         * <p>element-remake</p>
         */
        @NameInMap("RemakeType")
        public String remakeType;

        /**
         * <p>The current generation stage. Valid values: Preparing (preparation), Analyzing (content comprehension), Generating (creative script generation), and Rendering (rendering).</p>
         * 
         * <strong>example:</strong>
         * <p>Rendering</p>
         */
        @NameInMap("Stage")
        public String stage;

        /**
         * <p>The job status.</p>
         * 
         * <strong>example:</strong>
         * <p>Executing</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The user-defined data. The user data specified when the job was submitted is returned as is.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;NotifyAddress&quot;: &quot;<a href="https://example.com/callback">https://example.com/callback</a>&quot;
         * }</p>
         */
        @NameInMap("UserData")
        public String userData;

        public static GetVideoRemakeRenderJobResponseBodyJob build(java.util.Map<String, ?> map) throws Exception {
            GetVideoRemakeRenderJobResponseBodyJob self = new GetVideoRemakeRenderJobResponseBodyJob();
            return TeaModel.build(map, self);
        }

        public GetVideoRemakeRenderJobResponseBodyJob setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public GetVideoRemakeRenderJobResponseBodyJob setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public GetVideoRemakeRenderJobResponseBodyJob setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public GetVideoRemakeRenderJobResponseBodyJob setJobResult(GetVideoRemakeRenderJobResponseBodyJobJobResult jobResult) {
            this.jobResult = jobResult;
            return this;
        }
        public GetVideoRemakeRenderJobResponseBodyJobJobResult getJobResult() {
            return this.jobResult;
        }

        public GetVideoRemakeRenderJobResponseBodyJob setRemakeType(String remakeType) {
            this.remakeType = remakeType;
            return this;
        }
        public String getRemakeType() {
            return this.remakeType;
        }

        public GetVideoRemakeRenderJobResponseBodyJob setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

        public GetVideoRemakeRenderJobResponseBodyJob setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetVideoRemakeRenderJobResponseBodyJob setUserData(String userData) {
            this.userData = userData;
            return this;
        }
        public String getUserData() {
            return this.userData;
        }

    }

}
