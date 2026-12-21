// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class CreateC2paSignTaskRequest extends TeaModel {
    /**
     * <p>Specifies whether to allow overwriting when the target object already exists. This parameter is optional. The default value is false, which means the creation is rejected if the target object already exists. Set this parameter to true to allow overwriting existing objects, which supports in-place signing where the target object key can be the same as the source.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AllowOverwrite")
    public Boolean allowOverwrite;

    /**
     * <p>The name of the user&quot;s OSS bucket where the source file is located. This parameter, together with BucketRegionId and ObjectKey, forms the bucket source. Either this parameter or FileUrl is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example-bucket</p>
     */
    @NameInMap("BucketName")
    public String bucketName;

    /**
     * <p>The region ID of the user&quot;s OSS bucket where the source file is located. This parameter, together with BucketName and ObjectKey, forms the bucket source. Either this parameter or FileUrl is required. Example: cn-hangzhou.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("BucketRegionId")
    public String bucketRegionId;

    /**
     * <p>The ID of the certificate credential that the current account is authorized to use. This parameter is optional. When this parameter is specified, CAWG identity signing is enabled. If this parameter is left empty, standard C2PA signing is used.</p>
     * 
     * <strong>example:</strong>
     * <p>CAWG-DEMO</p>
     */
    @NameInMap("CawgCredentialId")
    public String cawgCredentialId;

    /**
     * <p>The list of custom assertions. This parameter is optional. Pass a JSON array character string. The original JSON text can be up to 4,096 UTF-8 bytes in length and contain up to 64 assertions. Each item must and can only contain label and data. data supports any JSON value. Objects and arrays can be nested up to 5 levels deep. JSON integers must be within the signed 64-bit range. The assertions are written into the manifest of the signature file and can be read and authenticated for integrity by label. For detailed formats, limits, and examples, refer to the supplementary description of request parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;label&quot;:&quot;com.example.internal&quot;,&quot;data&quot;:{&quot;meta_id&quot;:&quot;emp001&quot;,&quot;generation&quot;:{&quot;modelVersion&quot;:&quot;2.1&quot;,&quot;count&quot;:3},&quot;tags&quot;:[&quot;AI-generated&quot;,&quot;E-commerce&quot;],&quot;enabled&quot;:true,&quot;optional&quot;:null}}]</p>
     */
    @NameInMap("CustomAssertions")
    public String customAssertions;

    /**
     * <p>The absolute HTTP or HTTPS URL of signature file to be signed. The URL can be up to 4,096 characters in length and cannot contain URL user info. The URL path must end with a .jpg, .jpeg, .png, .mp4, .flac, .m4a, .mp3, or .wav file name. Signature file extension is case-insensitive. The URL query is not used for file name identification. The source URL must be accessible by the service and directly return an HTTP 200 status code. Redirection is not supported. The size of a single file cannot exceed 800 MiB.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/images/photo.png?token=xxx">https://example.com/images/photo.png?token=xxx</a></p>
     */
    @NameInMap("FileUrl")
    public String fileUrl;

    /**
     * <p>The complete HTTP or HTTPS URL of the ingredient that the service can directly download. This parameter is optional. If this parameter is omitted, left empty, or if the ingredient download fails or exceeds the size limit, the signing continues as if no external ingredient was provided.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/images/photo.png?token=xxx">https://example.com/images/photo.png?token=xxx</a></p>
     */
    @NameInMap("IngredientFileUrl")
    public String ingredientFileUrl;

    /**
     * <p>The object key of the source file in the user&quot;s OSS bucket. This parameter, together with BucketRegionId and BucketName, forms the bucket source. Either this parameter or FileUrl is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ai-deepsign/example.png</p>
     */
    @NameInMap("ObjectKey")
    public String objectKey;

    /**
     * <p>The name of the software that generated or processed the content. This parameter is optional. The value can be up to 128 characters in length, such as Example Studio 1.0. This software information is written into the content credentials of the signature file and is independent of SourceType and CustomAssertions.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud Qwen ImageGen</p>
     */
    @NameInMap("SoftwareAgent")
    public String softwareAgent;

    /**
     * <p>The content source type. This parameter is optional. The value can be up to 128 characters in length. It supports 19 short names and their corresponding complete HTTP URIs, and is case-sensitive. Examples include digitalCapture and trainedAlgorithmicMedia. The source declaration is written into the content credentials of the signature file. If this parameter is not specified, no additional source type is declared. The service denies invalid values during the creation phase. For the complete enumeration and URIs, refer to the supplementary description of request parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>trainedAlgorithmicMedia</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <p>The name of the user&quot;s OSS bucket to which the signing result is written. This parameter is optional. If this parameter is empty, the result is written to an internal bucket of the service and returned through SignedFileUrl.</p>
     * 
     * <strong>example:</strong>
     * <p>example-target-bucket</p>
     */
    @NameInMap("TargetBucketName")
    public String targetBucketName;

    /**
     * <p>The region ID of the target user&quot;s OSS bucket to which the signing result is written. This parameter is optional. If this parameter is empty, the source BucketRegionId is reused for same-region writes. For cross-region writes, this parameter must be explicitly specified.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("TargetBucketRegion")
    public String targetBucketRegion;

    /**
     * <p>The complete object key of the signing artifact written to the user&quot;s bucket. This parameter is optional and must be provided together with TargetBucketName. It must start with ai-deepsign-signed/ and be a complete object name with an extension, not a directory prefix. The server does not append the _signed suffix or a trailing slash.</p>
     * 
     * <strong>example:</strong>
     * <p>ai-deepsign-signed/2026/photo.png</p>
     */
    @NameInMap("TargetObjectKey")
    public String targetObjectKey;

    public static CreateC2paSignTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateC2paSignTaskRequest self = new CreateC2paSignTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateC2paSignTaskRequest setAllowOverwrite(Boolean allowOverwrite) {
        this.allowOverwrite = allowOverwrite;
        return this;
    }
    public Boolean getAllowOverwrite() {
        return this.allowOverwrite;
    }

    public CreateC2paSignTaskRequest setBucketName(String bucketName) {
        this.bucketName = bucketName;
        return this;
    }
    public String getBucketName() {
        return this.bucketName;
    }

    public CreateC2paSignTaskRequest setBucketRegionId(String bucketRegionId) {
        this.bucketRegionId = bucketRegionId;
        return this;
    }
    public String getBucketRegionId() {
        return this.bucketRegionId;
    }

    public CreateC2paSignTaskRequest setCawgCredentialId(String cawgCredentialId) {
        this.cawgCredentialId = cawgCredentialId;
        return this;
    }
    public String getCawgCredentialId() {
        return this.cawgCredentialId;
    }

    public CreateC2paSignTaskRequest setCustomAssertions(String customAssertions) {
        this.customAssertions = customAssertions;
        return this;
    }
    public String getCustomAssertions() {
        return this.customAssertions;
    }

    public CreateC2paSignTaskRequest setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
        return this;
    }
    public String getFileUrl() {
        return this.fileUrl;
    }

    public CreateC2paSignTaskRequest setIngredientFileUrl(String ingredientFileUrl) {
        this.ingredientFileUrl = ingredientFileUrl;
        return this;
    }
    public String getIngredientFileUrl() {
        return this.ingredientFileUrl;
    }

    public CreateC2paSignTaskRequest setObjectKey(String objectKey) {
        this.objectKey = objectKey;
        return this;
    }
    public String getObjectKey() {
        return this.objectKey;
    }

    public CreateC2paSignTaskRequest setSoftwareAgent(String softwareAgent) {
        this.softwareAgent = softwareAgent;
        return this;
    }
    public String getSoftwareAgent() {
        return this.softwareAgent;
    }

    public CreateC2paSignTaskRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public CreateC2paSignTaskRequest setTargetBucketName(String targetBucketName) {
        this.targetBucketName = targetBucketName;
        return this;
    }
    public String getTargetBucketName() {
        return this.targetBucketName;
    }

    public CreateC2paSignTaskRequest setTargetBucketRegion(String targetBucketRegion) {
        this.targetBucketRegion = targetBucketRegion;
        return this;
    }
    public String getTargetBucketRegion() {
        return this.targetBucketRegion;
    }

    public CreateC2paSignTaskRequest setTargetObjectKey(String targetObjectKey) {
        this.targetObjectKey = targetObjectKey;
        return this;
    }
    public String getTargetObjectKey() {
        return this.targetObjectKey;
    }

}
