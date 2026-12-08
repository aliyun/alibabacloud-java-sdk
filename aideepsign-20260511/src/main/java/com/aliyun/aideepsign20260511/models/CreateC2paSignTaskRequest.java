// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class CreateC2paSignTaskRequest extends TeaModel {
    /**
     * <p>Specifies whether to allow overwriting when the destination object already exists. Default value: false. If the destination object exists and this parameter is set to false, the creation is rejected. If this parameter is set to true, existing objects can be overwritten, which supports in-place signing where the destination object key can be the same as the source.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AllowOverwrite")
    public Boolean allowOverwrite;

    /**
     * <p>The name of the user&quot;s OSS bucket where the source file is located. This parameter, together with BucketRegionId and ObjectKey, forms the bucket source. You must specify either this parameter or FileUrl.</p>
     * 
     * <strong>example:</strong>
     * <p>example-bucket</p>
     */
    @NameInMap("BucketName")
    public String bucketName;

    /**
     * <p>The region ID of the user&quot;s OSS bucket where the source file is located. This parameter, together with BucketName and ObjectKey, forms the bucket source. You must specify either this parameter or FileUrl. Example: cn-hangzhou.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("BucketRegionId")
    public String bucketRegionId;

    /**
     * <p>Optional. If you specify the ID of a certificate credential that the current account is authorized to use, CAWG identity signing is enabled. If this parameter is left empty, standard C2PA signing is used.</p>
     * 
     * <strong>example:</strong>
     * <p>CAWG-DEMO</p>
     */
    @NameInMap("CawgCredentialId")
    public String cawgCredentialId;

    /**
     * <p>The optional list of custom assertions. Pass a character string representing a JSON array. The original JSON text can be up to 4,096 UTF-8 bytes in length and contain up to 64 assertions. Each item must and can only contain <code>label</code> and <code>data</code>. <code>data</code> supports any JSON value. Objects and arrays can be nested up to 5 levels deep. JSON integers must be within the signed 64-bit range. The assertions are written into the manifest of the signature file and can be read and authenticated for integrity by <code>label</code>. For detailed formats, limits, and examples, see the supplementary description of request parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;label&quot;:&quot;com.example.internal&quot;,&quot;data&quot;:{&quot;meta_id&quot;:&quot;emp001&quot;,&quot;generation&quot;:{&quot;modelVersion&quot;:&quot;2.1&quot;,&quot;count&quot;:3},&quot;tags&quot;:[&quot;AI-generated&quot;,&quot;E-commerce&quot;],&quot;enabled&quot;:true,&quot;optional&quot;:null}}]</p>
     */
    @NameInMap("CustomAssertions")
    public String customAssertions;

    /**
     * <p>The absolute HTTP or HTTPS URL of signature file to be signed. The URL can be up to 4,096 characters in length and cannot contain URL user information. The URL path must end with a <code>.jpg</code>, <code>.jpeg</code>, <code>.png</code>, <code>.mp4</code>, <code>.flac</code>, <code>.m4a</code>, <code>.mp3</code>, or <code>.wav</code> file name. Signature file extension is case-insensitive. The URL query is not used for file name identification. The source URL must be accessible by the service and directly return an HTTP 200 status code. Redirection is not supported. The size of a single file cannot exceed 800 MiB.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/images/photo.png?token=xxx">https://example.com/images/photo.png?token=xxx</a></p>
     */
    @NameInMap("FileUrl")
    public String fileUrl;

    /**
     * <p>The object key of the source file in the user&quot;s OSS bucket. This parameter, together with BucketRegionId and BucketName, forms the bucket source. You must specify either this parameter or FileUrl.</p>
     * 
     * <strong>example:</strong>
     * <p>ai-deepsign/example.png</p>
     */
    @NameInMap("ObjectKey")
    public String objectKey;

    /**
     * <p>The optional name of the software that generated or processed the content. The value can be up to 128 characters in length, such as <code>Example Studio 1.0</code>. This software information is written into the content credentials of the signature file and is independent of <code>SourceType</code> and <code>CustomAssertions</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud Qwen ImageGen</p>
     */
    @NameInMap("SoftwareAgent")
    public String softwareAgent;

    /**
     * <p>The optional content source type. The value can be up to 128 characters in length. It supports 19 short names and their corresponding full HTTP URIs, and is case-sensitive. Examples include <code>digitalCapture</code> and <code>trainedAlgorithmicMedia</code>. The source declaration is written into the content credentials of the signature file. If this parameter is left empty, no additional source type is declared. The service will deny invalid values during the creation phase. For the complete enumeration and URIs, see the supplementary description of request parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>trainedAlgorithmicMedia</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <p>The optional name of the user&quot;s OSS bucket to which the signing result is written. If this parameter is left empty, the result is written to an internal bucket of the service and returned by using SignedFileUrl.</p>
     * 
     * <strong>example:</strong>
     * <p>example-target-bucket</p>
     */
    @NameInMap("TargetBucketName")
    public String targetBucketName;

    /**
     * <p>The optional region ID of the user&quot;s destination OSS bucket to which the signing result is written. If this parameter is left empty, the source BucketRegionId is reused for same-region writes. You must explicitly specify this parameter for cross-region writes.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("TargetBucketRegion")
    public String targetBucketRegion;

    /**
     * <p>The optional full object key of the signing artifact written to the user&quot;s bucket. This parameter must be provided together with TargetBucketName. It must start with <code>ai-deepsign-signed/</code> and be a full object name with an extension, not a directory prefix. The server does not append the <code>_signed</code> suffix or a trailing slash.</p>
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
