// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class CreateWatermarkSignTaskRequest extends TeaModel {
    /**
     * <p>Optional. Specifies whether to allow overwriting when the target object already exists. Default value: false. If set to false, the creation is rejected when the target object exists. If set to true, existing objects can be overwritten, which supports in-place signing where the target object key can be the same as the source.</p>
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
     * <p>12xxx33</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Optional. The custom C2PA assertions in the JSON array string format. You can specify up to 64 assertions, and each assertion cannot exceed 4,096 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;label&quot;:&quot;com.xxx.internal&quot;,&quot;data&quot;:{&quot;meta_id&quot;:&quot;emp001&quot;,&quot;generation&quot;:{&quot;modelVersion&quot;:&quot;2.1&quot;,&quot;count&quot;:3},&quot;tags&quot;:[&quot;AI-generated&quot;,&quot;E-commerce&quot;],&quot;enabled&quot;:true,&quot;optional&quot;:null}}]</p>
     */
    @NameInMap("CustomAssertions")
    public String customAssertions;

    /**
     * <p>The file type. Valid values:</p>
     * <ul>
     * <li>image: Image.</li>
     * <li>video: Video.</li>
     * <li>audio: Audio.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>video</p>
     */
    @NameInMap("FileType")
    public String fileType;

    /**
     * <p>The URL of the file to be processed. The file can be an image, video, or audio file. Only HTTP and HTTPS protocols are supported. The source file extension is validated based on the intersection of C2PA signing capabilities and watermark level capabilities. For images, only .jpg, .jpeg, and .png are supported. For videos, only .mp4 is supported, with a duration of up to 10 minutes and a size of up to 100 MB. For audio, only .flac, .m4a, .mp3, and .wav are supported.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/images/photo.png?token=xxx">https://example.com/images/photo.png?token=xxx</a></p>
     */
    @NameInMap("FileUrl")
    public String fileUrl;

    /**
     * <p>Optional. The complete HTTP or HTTPS URL of the external C2PA ingredient that the service can directly download. If this parameter is omitted, left empty, or if the ingredient download fails or exceeds the size limit, the signing process continues without the external ingredient.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/images/photo.png?token=xxx">https://example.com/images/photo.png?token=xxx</a></p>
     */
    @NameInMap("IngredientFileUrl")
    public String ingredientFileUrl;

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
     * <p>The extended parameters in the &quot;key:value&quot; string format. Supported keys:</p>
     * <ul>
     * <li>embed_frame_step (integer ≥ 1): The frame sampling interval. A value of N indicates that a watermark is embedded in one out of every N frames. Default value: 1, which means watermarks are embedded in all frames.</li>
     * </ul>
     * <p>Precautions:</p>
     * <ol>
     * <li>embed_frame_step is valid only for videos. If it is passed for non-video files, an InvalidParam error is returned.</li>
     * <li>Unknown keys are ignored. If the key-value format is invalid, an InvalidParam error is returned. This parameter is not required for extraction.</li>
     * </ol>
     * 
     * <strong>example:</strong>
     * <p>&quot;embed_frame_step:2&quot;</p>
     */
    @NameInMap("Reserved")
    public String reserved;

    /**
     * <p>Optional. The name of the software that generated the content, used for C2PA tracing.</p>
     * 
     * <strong>example:</strong>
     * <p>Adobe Photoshop 25.0</p>
     */
    @NameInMap("SoftwareAgent")
    public String softwareAgent;

    /**
     * <p>Optional. The content source type for C2PA tracing. Maximum length: 128 characters. It supports 19 short names and their corresponding complete HTTP URIs, and is case-sensitive. Examples: digitalCapture and trainedAlgorithmicMedia. The source declaration is written into the content credentials of the signature file. If this parameter is not specified, no additional declaration is made. The service will deny invalid values during the creation phase. For the complete enumeration and URIs, refer to the supplementary description of request parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>digitalCapture</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <p>Optional. The name of the user&quot;s OSS bucket to which the signing result is written. If this parameter is left empty, the result is written to an internal bucket of the service and returned through SignedFileUrl.</p>
     * 
     * <strong>example:</strong>
     * <p>test-bucket</p>
     */
    @NameInMap("TargetBucketName")
    public String targetBucketName;

    /**
     * <p>The region ID of the user&quot;s OSS bucket. This parameter is required when TargetBucketName is not empty. Example: cn-hangzhou.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("TargetBucketRegion")
    public String targetBucketRegion;

    /**
     * <p>Optional. The complete object key of the signing result written to the user&quot;s bucket. This parameter must be provided together with TargetBucketName. It must start with ai-deepsign-signed/ and be a complete object name with an extension, not a directory prefix. The server does not append the _signed suffix or a trailing slash.</p>
     * 
     * <strong>example:</strong>
     * <p>ai-deepsign-signed/2026/photo.png</p>
     */
    @NameInMap("TargetObjectKey")
    public String targetObjectKey;

    /**
     * <p>The watermark content.</p>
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

    public CreateWatermarkSignTaskRequest setIngredientFileUrl(String ingredientFileUrl) {
        this.ingredientFileUrl = ingredientFileUrl;
        return this;
    }
    public String getIngredientFileUrl() {
        return this.ingredientFileUrl;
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
