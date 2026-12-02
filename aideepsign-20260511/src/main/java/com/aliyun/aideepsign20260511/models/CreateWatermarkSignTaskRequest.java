// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class CreateWatermarkSignTaskRequest extends TeaModel {
    /**
     * <p>Specifies whether to allow overwriting when the target object already exists. Default value: false. If the target object exists, the creation is rejected. Set this parameter to true to allow overwriting existing objects and support in-place signing, where the target object key can be the same as the source.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AllowOverwrite")
    public Boolean allowOverwrite;

    /**
     * <p>The idempotency parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>xxx</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The optional custom C2PA assertions provided as a JSON array string. Up to 64 assertions are supported, and each assertion cannot exceed 4,096 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;label&quot;:&quot;com.xxx.internal&quot;,&quot;data&quot;:{&quot;meta_id&quot;:&quot;emp001&quot;,&quot;generation&quot;:{&quot;modelVersion&quot;:&quot;2.1&quot;,&quot;count&quot;:3},&quot;tags&quot;:[&quot;AI-generated&quot;,&quot;E-commerce&quot;],&quot;enabled&quot;:true,&quot;optional&quot;:null}}]</p>
     */
    @NameInMap("CustomAssertions")
    public String customAssertions;

    /**
     * <p>The file type. Valid values: image, video, and audio. For audio files, watermarks are always processed through the Elastic Algorithm Service (EAS) pipeline with a fixed capacity of 32 bits (auto_len is invalid), and the file extension of the signed output is always .wav.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>video</p>
     */
    @NameInMap("FileType")
    public String fileType;

    /**
     * <p>The URL of the file to be processed. Either this parameter or ObjectKey is required. Images, videos, and audio files are supported, and only the HTTP and HTTPS protocols are supported. The source file extension is validated against the intersection of C2PA signing capabilities and watermark tier capabilities: only .jpg, .jpeg, and .png for images, only .mp4 (up to 10 minutes and 100 MB) for videos, and only .flac, .m4a, .mp3, and .wav for audio files.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/images/photo.png?token=xxx">https://example.com/images/photo.png?token=xxx</a></p>
     */
    @NameInMap("FileUrl")
    public String fileUrl;

    /**
     * <p>The watermark embedding strength. Valid values: 0 to 3. Default value: 2. A higher strength indicates better robustness but lower visual quality.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;2&quot;</p>
     */
    @NameInMap("Level")
    public String level;

    /**
     * <p>The reserved parameter used to pass extended parameters such as subkeys, for example, subkey:xxx. The subkey is used to isolate different customers under the same primary key and cannot contain commas.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("Reserved")
    public String reserved;

    /**
     * <p>The optional name of the software that generated the content for C2PA tracing. The current version does not support writing to the DigiCert manifest.</p>
     * 
     * <strong>example:</strong>
     * <p>Adobe Photoshop 25.0</p>
     */
    @NameInMap("SoftwareAgent")
    public String softwareAgent;

    /**
     * <p>The optional content source type for C2PA tracing. The current version does not support writing to the DigiCert manifest.</p>
     * 
     * <strong>example:</strong>
     * <p>digitalCapture</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <p>The optional name of the user&quot;s Object Storage Service (OSS) bucket to which the signing result is written. If this parameter is empty, the result is written to an internal bucket of the service and returned through SignedFileUrl.</p>
     * 
     * <strong>example:</strong>
     * <p>test-bucket</p>
     */
    @NameInMap("TargetBucketName")
    public String targetBucketName;

    /**
     * <p>The region ID of the user&quot;s OSS bucket. This parameter is required when TargetBucketName is not empty, for example, cn-hangzhou.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("TargetBucketRegion")
    public String targetBucketRegion;

    /**
     * <p>The optional complete object key for writing the signed output to the user&quot;s bucket. This parameter must be provided together with TargetBucketName. It must start with ai-deepsign-signed/ and be a complete object name with a file extension, rather than a directory prefix. The server does not append the _signed suffix or a trailing slash.</p>
     * 
     * <strong>example:</strong>
     * <p>ai-deepsign-signed/2026/photo.png</p>
     */
    @NameInMap("TargetObjectKey")
    public String targetObjectKey;

    /**
     * <p>The watermark content. The service internally maps this content to an integer watermark ID and restores the original content upon extraction.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>wm-e2e-85970647</p>
     */
    @NameInMap("WatermarkContent")
    public String watermarkContent;

    public static CreateWatermarkSignTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateWatermarkSignTaskRequest self = new CreateWatermarkSignTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateWatermarkSignTaskRequest setAllowOverwrite(Boolean allowOverwrite) {
        this.allowOverwrite = allowOverwrite;
        return this;
    }
    public Boolean getAllowOverwrite() {
        return this.allowOverwrite;
    }

    public CreateWatermarkSignTaskRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateWatermarkSignTaskRequest setCustomAssertions(String customAssertions) {
        this.customAssertions = customAssertions;
        return this;
    }
    public String getCustomAssertions() {
        return this.customAssertions;
    }

    public CreateWatermarkSignTaskRequest setFileType(String fileType) {
        this.fileType = fileType;
        return this;
    }
    public String getFileType() {
        return this.fileType;
    }

    public CreateWatermarkSignTaskRequest setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
        return this;
    }
    public String getFileUrl() {
        return this.fileUrl;
    }

    public CreateWatermarkSignTaskRequest setLevel(String level) {
        this.level = level;
        return this;
    }
    public String getLevel() {
        return this.level;
    }

    public CreateWatermarkSignTaskRequest setReserved(String reserved) {
        this.reserved = reserved;
        return this;
    }
    public String getReserved() {
        return this.reserved;
    }

    public CreateWatermarkSignTaskRequest setSoftwareAgent(String softwareAgent) {
        this.softwareAgent = softwareAgent;
        return this;
    }
    public String getSoftwareAgent() {
        return this.softwareAgent;
    }

    public CreateWatermarkSignTaskRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public CreateWatermarkSignTaskRequest setTargetBucketName(String targetBucketName) {
        this.targetBucketName = targetBucketName;
        return this;
    }
    public String getTargetBucketName() {
        return this.targetBucketName;
    }

    public CreateWatermarkSignTaskRequest setTargetBucketRegion(String targetBucketRegion) {
        this.targetBucketRegion = targetBucketRegion;
        return this;
    }
    public String getTargetBucketRegion() {
        return this.targetBucketRegion;
    }

    public CreateWatermarkSignTaskRequest setTargetObjectKey(String targetObjectKey) {
        this.targetObjectKey = targetObjectKey;
        return this;
    }
    public String getTargetObjectKey() {
        return this.targetObjectKey;
    }

    public CreateWatermarkSignTaskRequest setWatermarkContent(String watermarkContent) {
        this.watermarkContent = watermarkContent;
        return this;
    }
    public String getWatermarkContent() {
        return this.watermarkContent;
    }

}
