// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitStoryboardMaterialGenerateResponseBody extends TeaModel {
    /**
     * <p>The list of artifacts.</p>
     * 
     * <strong>example:</strong>
     * <p>[{
     * &quot;name&quot;:&quot;inf&quot;
     * }]</p>
     */
    @NameInMap("Artifacts")
    public java.util.List<SubmitStoryboardMaterialGenerateResponseBodyArtifacts> artifacts;

    /**
     * <p>The job ID.</p>
     * 
     * <strong>example:</strong>
     * <p>batch_cc3434b015734059</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>01A1570B-1F60-5A60-8864-E45E1990B315</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SubmitStoryboardMaterialGenerateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitStoryboardMaterialGenerateResponseBody self = new SubmitStoryboardMaterialGenerateResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitStoryboardMaterialGenerateResponseBody setArtifacts(java.util.List<SubmitStoryboardMaterialGenerateResponseBodyArtifacts> artifacts) {
        this.artifacts = artifacts;
        return this;
    }
    public java.util.List<SubmitStoryboardMaterialGenerateResponseBodyArtifacts> getArtifacts() {
        return this.artifacts;
    }

    public SubmitStoryboardMaterialGenerateResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public SubmitStoryboardMaterialGenerateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SubmitStoryboardMaterialGenerateResponseBodyArtifacts extends TeaModel {
        /**
         * <p>The artifact ID, which is the media asset ID obtained after registration.</p>
         * 
         * <strong>example:</strong>
         * <p>xxxx77i16crgqtn96ip914bmixxxx</p>
         */
        @NameInMap("AssetId")
        public String assetId;

        /**
         * <p>The artifact name. The name of the same artifact must remain consistent across consecutive calls.</p>
         * 
         * <strong>example:</strong>
         * <p>test_00x</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The artifact status. Valid values: generating, completed, failed.</p>
         * 
         * <strong>example:</strong>
         * <p>generating</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The asset type. Valid values: image, audio, video, document, mainBody, editing.</p>
         * 
         * <strong>example:</strong>
         * <p>image</p>
         */
        @NameInMap("Type")
        public String type;

        public static SubmitStoryboardMaterialGenerateResponseBodyArtifacts build(java.util.Map<String, ?> map) throws Exception {
            SubmitStoryboardMaterialGenerateResponseBodyArtifacts self = new SubmitStoryboardMaterialGenerateResponseBodyArtifacts();
            return TeaModel.build(map, self);
        }

        public SubmitStoryboardMaterialGenerateResponseBodyArtifacts setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public SubmitStoryboardMaterialGenerateResponseBodyArtifacts setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public SubmitStoryboardMaterialGenerateResponseBodyArtifacts setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public SubmitStoryboardMaterialGenerateResponseBodyArtifacts setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
