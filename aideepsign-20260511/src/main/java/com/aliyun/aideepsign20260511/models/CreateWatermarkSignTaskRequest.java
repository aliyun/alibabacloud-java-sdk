// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class CreateWatermarkSignTaskRequest extends TeaModel {
    /**
     * <p>Specifies whether to allow overwriting when the target object already exists. Default value: false. If the default value is used and the target object exists, the creation is rejected. If you set this parameter to true, existing objects can be overwritten, which supports in-place signing where the target object key can be the same as the source object key.</p>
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
     * <p>The optional custom C2PA assertions. The value is a JSON array string. You can specify up to 64 assertions, and each assertion cannot exceed 4,096 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;label&quot;:&quot;com.xxx.internal&quot;,&quot;data&quot;:{&quot;meta_id&quot;:&quot;emp001&quot;,&quot;generation&quot;:{&quot;modelVersion&quot;:&quot;2.1&quot;,&quot;count&quot;:3},&quot;tags&quot;:[&quot;AI-generated&quot;,&quot;E-commerce&quot;],&quot;enabled&quot;:true,&quot;optional&quot;:null}}]</p>
     */
    @NameInMap("CustomAssertions")
    public String customAssertions;

    /**
     * <p>The file type. Valid values: image, video, and audio. For audio files, watermarks are always processed through the EAS pipeline, the capacity is always 32 bits (auto_len is invalid), and the file name extension of the signed output is always .wav.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>video</p>
     */
    @NameInMap("FileType")
    public String fileType;

    /**
     * <p>The URL of the file to be processed. You must specify either this parameter or ObjectKey. Images, videos, and audio files are supported. Only HTTP and HTTPS protocols are supported. The source file name extension is verified based on the intersection of the C2PA signing capabilities and the watermark level capabilities. For images, only .jpg, .jpeg, and .png are supported. For videos, only .mp4 is supported, and the video duration cannot exceed 10 minutes and the file size cannot exceed 100 MB. For audio files, only .flac, .m4a, .mp3, and .wav are supported.</p>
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
     * <p>The reserved parameter. It is used to pass extended parameters such as subkeys. Example: subkey:xxx. A subkey is used to isolate different customers under the same primary key and cannot contain commas.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("Reserved")
    public String reserved;

    /**
     * <p>The optional name of the software that generated the content. It is used for C2PA tracing. The current version does not support writing to the DigiCert manifest.</p>
     * 
     * <strong>example:</strong>
     * <p>Adobe Photoshop 25.0</p>
     */
    @NameInMap("SoftwareAgent")
    public String softwareAgent;

    /**
     * <p>The optional content source type. It is used for C2PA tracing. The current version does not support writing to the DigiCert manifest.</p>
     * 
     * <strong>example:</strong>
     * <p>digitalCapture</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <p>The optional name of the user&quot;s OSS bucket to which the signing result is written. If this parameter is left empty, the result is written to an internal bucket of the service and returned through SignedFileUrl.</p>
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
     * <p>The optional full object key of the signed output written to the user&quot;s bucket. This parameter must be provided together with TargetBucketName. The value must start with ai-deepsign-signed/ and must be a full object name including the file name extension, not a directory prefix. The server does not append the _signed suffix or a trailing slash.</p>
     * 
     * <strong>example:</strong>
     * <p>ai-deepsign-signed/2026/photo.png</p>
     */
    @NameInMap("TargetObjectKey")
    public String targetObjectKey;

    /**
     * <p>The watermark content. The service internally maps the content to an integer watermark ID and restores the original content when the watermark is extracted.</p>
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
