// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitStoryboardShotGenerateResponseBody extends TeaModel {
    /**
     * <p>The list of output assets.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Status&quot;:&quot;generating&quot;, &quot;Type&quot;: &quot;video&quot;, &quot;Name&quot;: &quot;shot_02&quot;}]</p>
     */
    @NameInMap("Artifacts")
    public java.util.List<SubmitStoryboardShotGenerateResponseBodyArtifacts> artifacts;

    /**
     * <p>The job ID.</p>
     * 
     * <strong>example:</strong>
     * <p>batch_cf547e0d29a94b5f</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>01A1A984-B0BB-5E82-BEF5-C3D137B80A9C</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SubmitStoryboardShotGenerateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitStoryboardShotGenerateResponseBody self = new SubmitStoryboardShotGenerateResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitStoryboardShotGenerateResponseBody setArtifacts(java.util.List<SubmitStoryboardShotGenerateResponseBodyArtifacts> artifacts) {
        this.artifacts = artifacts;
        return this;
    }
    public java.util.List<SubmitStoryboardShotGenerateResponseBodyArtifacts> getArtifacts() {
        return this.artifacts;
    }

    public SubmitStoryboardShotGenerateResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public SubmitStoryboardShotGenerateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SubmitStoryboardShotGenerateResponseBodyArtifacts extends TeaModel {
        /**
         * <p>The asset ID, which is the media asset ID obtained after registration.</p>
         * 
         * <strong>example:</strong>
         * <p>xxxx77i16crgqtn96ip914bmixxxx</p>
         */
        @NameInMap("AssetId")
        public String assetId;

        /**
         * <p>The asset name. The name of the same asset must remain consistent across consecutive calls.</p>
         * 
         * <strong>example:</strong>
         * <p>test_00x</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The asset status. Valid values: generating, completed, and failed.</p>
         * 
         * <strong>example:</strong>
         * <p>completed</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The asset type. Valid values: image, audio, video, document, mainBody, and editing.</p>
         * 
         * <strong>example:</strong>
         * <p>image</p>
         */
        @NameInMap("Type")
        public String type;

        public static SubmitStoryboardShotGenerateResponseBodyArtifacts build(java.util.Map<String, ?> map) throws Exception {
            SubmitStoryboardShotGenerateResponseBodyArtifacts self = new SubmitStoryboardShotGenerateResponseBodyArtifacts();
            return TeaModel.build(map, self);
        }

        public SubmitStoryboardShotGenerateResponseBodyArtifacts setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public SubmitStoryboardShotGenerateResponseBodyArtifacts setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public SubmitStoryboardShotGenerateResponseBodyArtifacts setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public SubmitStoryboardShotGenerateResponseBodyArtifacts setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
