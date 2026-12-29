// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitStoryboardComposeResponseBody extends TeaModel {
    /**
     * <p>The list of assets.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Status&quot;:&quot;generating&quot;,&quot;Type&quot;:&quot;video&quot;,&quot;Name&quot;:&quot;47_0b24835a7a474cb1ae59a654eb583b62&quot;}]</p>
     */
    @NameInMap("Artifacts")
    public java.util.List<SubmitStoryboardComposeResponseBodyArtifacts> artifacts;

    /**
     * <p>The job ID.</p>
     * 
     * <strong>example:</strong>
     * <p>d89255015be749b0a449f6f72c07eef0</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>01A1A98A-6958-53F5-A59C-4DBA1A688952</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SubmitStoryboardComposeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitStoryboardComposeResponseBody self = new SubmitStoryboardComposeResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitStoryboardComposeResponseBody setArtifacts(java.util.List<SubmitStoryboardComposeResponseBodyArtifacts> artifacts) {
        this.artifacts = artifacts;
        return this;
    }
    public java.util.List<SubmitStoryboardComposeResponseBodyArtifacts> getArtifacts() {
        return this.artifacts;
    }

    public SubmitStoryboardComposeResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public SubmitStoryboardComposeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SubmitStoryboardComposeResponseBodyArtifacts extends TeaModel {
        /**
         * <p>The ID of the asset, which is the media asset ID obtained after registration.</p>
         * 
         * <strong>example:</strong>
         * <p>xxxx77i16crgqtn96ip914bmixxxx</p>
         */
        @NameInMap("AssetId")
        public String assetId;

        /**
         * <p>The name of the asset. The name of the same asset must remain consistent across calls.</p>
         * 
         * <strong>example:</strong>
         * <p>test_pre</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The status of the asset. Valid values: generating, completed, and failed.</p>
         * 
         * <strong>example:</strong>
         * <p>generating</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The Asset Type. Valid values: image, audio, video, document, mainBody, and editing.</p>
         * 
         * <strong>example:</strong>
         * <p>editing</p>
         */
        @NameInMap("Type")
        public String type;

        public static SubmitStoryboardComposeResponseBodyArtifacts build(java.util.Map<String, ?> map) throws Exception {
            SubmitStoryboardComposeResponseBodyArtifacts self = new SubmitStoryboardComposeResponseBodyArtifacts();
            return TeaModel.build(map, self);
        }

        public SubmitStoryboardComposeResponseBodyArtifacts setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public SubmitStoryboardComposeResponseBodyArtifacts setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public SubmitStoryboardComposeResponseBodyArtifacts setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public SubmitStoryboardComposeResponseBodyArtifacts setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
