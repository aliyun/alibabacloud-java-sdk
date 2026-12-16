// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitVideoEnhanceJobResponseBody extends TeaModel {
    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>[{}]</p>
     */
    @NameInMap("Artifacts")
    public java.util.List<SubmitVideoEnhanceJobResponseBodyArtifacts> artifacts;

    /**
     * <p>The task details.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Job")
    public SubmitVideoEnhanceJobResponseBodyJob job;

    /**
     * <p>The ID of the task.</p>
     * 
     * <strong>example:</strong>
     * <p>ag_3e761e9d1140c42a1b7****</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p><strong><strong>63E8B7C7-4812-46AD-0FA56029AC86</strong></strong></p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SubmitVideoEnhanceJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitVideoEnhanceJobResponseBody self = new SubmitVideoEnhanceJobResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitVideoEnhanceJobResponseBody setArtifacts(java.util.List<SubmitVideoEnhanceJobResponseBodyArtifacts> artifacts) {
        this.artifacts = artifacts;
        return this;
    }
    public java.util.List<SubmitVideoEnhanceJobResponseBodyArtifacts> getArtifacts() {
        return this.artifacts;
    }

    public SubmitVideoEnhanceJobResponseBody setJob(SubmitVideoEnhanceJobResponseBodyJob job) {
        this.job = job;
        return this;
    }
    public SubmitVideoEnhanceJobResponseBodyJob getJob() {
        return this.job;
    }

    public SubmitVideoEnhanceJobResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public SubmitVideoEnhanceJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SubmitVideoEnhanceJobResponseBodyArtifacts extends TeaModel {
        /**
         * <p>The ID of the artifact, which is the media asset ID. This parameter is returned when the artifact status is completed.</p>
         * 
         * <strong>example:</strong>
         * <p>1980</p>
         */
        @NameInMap("AssetId")
        public String assetId;

        /**
         * <p>The name of the artifact. The name remains consistent across calls.</p>
         * 
         * <strong>example:</strong>
         * <p>test_00x</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The status of the artifact. Valid values: generating, completed, and failed.</p>
         * 
         * <strong>example:</strong>
         * <p>generating</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The asset type. Valid value: video.</p>
         * 
         * <strong>example:</strong>
         * <p>image</p>
         */
        @NameInMap("Type")
        public String type;

        public static SubmitVideoEnhanceJobResponseBodyArtifacts build(java.util.Map<String, ?> map) throws Exception {
            SubmitVideoEnhanceJobResponseBodyArtifacts self = new SubmitVideoEnhanceJobResponseBodyArtifacts();
            return TeaModel.build(map, self);
        }

        public SubmitVideoEnhanceJobResponseBodyArtifacts setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public SubmitVideoEnhanceJobResponseBodyArtifacts setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public SubmitVideoEnhanceJobResponseBodyArtifacts setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public SubmitVideoEnhanceJobResponseBodyArtifacts setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class SubmitVideoEnhanceJobResponseBodyJob extends TeaModel {
        /**
         * <p>The output codec. Valid values: <code>H264</code> and <code>H265</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>H264</p>
         */
        @NameInMap("Codec")
        public String codec;

        /**
         * <p>The ID of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("JobId")
        public String jobId;

        /**
         * <p>The media asset ID in Wanjing Yike.</p>
         * 
         * <strong>example:</strong>
         * <p>c77204b0b30671f1a21be7f6c5496302</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>The enhancement model type. Valid value: <code>WonderVSR-Pro</code>. This parameter is returned only if the Model parameter is specified when the task is submitted.</p>
         * 
         * <strong>example:</strong>
         * <p>WonderVSR-Pro</p>
         */
        @NameInMap("Model")
        public String model;

        /**
         * <p>The name of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The status of the task. Valid values:</p>
         * <ul>
         * <li>Init: The task is initialized.</li>
         * <li>Processing: The task is running.</li>
         * <li>Success: The task is successful.</li>
         * <li>Fail: The task failed.</li>
         * <li>Cancelled: The task is canceled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Processing</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The target short edge of the resolution.</p>
         * 
         * <strong>example:</strong>
         * <p>720</p>
         */
        @NameInMap("TargetShortEdge")
        public Integer targetShortEdge;

        public static SubmitVideoEnhanceJobResponseBodyJob build(java.util.Map<String, ?> map) throws Exception {
            SubmitVideoEnhanceJobResponseBodyJob self = new SubmitVideoEnhanceJobResponseBodyJob();
            return TeaModel.build(map, self);
        }

        public SubmitVideoEnhanceJobResponseBodyJob setCodec(String codec) {
            this.codec = codec;
            return this;
        }
        public String getCodec() {
            return this.codec;
        }

        public SubmitVideoEnhanceJobResponseBodyJob setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public SubmitVideoEnhanceJobResponseBodyJob setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public SubmitVideoEnhanceJobResponseBodyJob setModel(String model) {
            this.model = model;
            return this;
        }
        public String getModel() {
            return this.model;
        }

        public SubmitVideoEnhanceJobResponseBodyJob setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public SubmitVideoEnhanceJobResponseBodyJob setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public SubmitVideoEnhanceJobResponseBodyJob setTargetShortEdge(Integer targetShortEdge) {
            this.targetShortEdge = targetShortEdge;
            return this;
        }
        public Integer getTargetShortEdge() {
            return this.targetShortEdge;
        }

    }

}
