// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class CreateUploadMediaRequest extends TeaModel {
    /**
     * <p>The <strong>business configuration JSON</strong>, which includes ProductionId and FolderId.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;ProductionId&quot;: &quot;pd_***&quot;, &quot;FolderId&quot;: &quot;fd_***&quot;}</p>
     */
    @NameInMap("BizConfig")
    public String bizConfig;

    /**
     * <p>The upload credential type. Valid values:</p>
     * <ul>
     * <li>STS_TOKEN: Default value. Used for direct upload by using the OSS SDK.</li>
     * <li>POST_POLICY: Used for form-based upload.</li>
     * <li>PRESIGNED_URL: Used for pre-signed PUT upload.</li>
     * <li>UPLOAD_TICKET: Ticket mode. The actual credential is issued only when the ticket is exchanged.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>STS_TOKEN</p>
     */
    @NameInMap("CredentialType")
    public String credentialType;

    /**
     * <p>The entity ID. Default value: AiSaasMediaAsset. You can ignore this parameter for general calls.</p>
     * 
     * <strong>example:</strong>
     * <p>AiSaasMediaAsset</p>
     */
    @NameInMap("EntityId")
    public String entityId;

    /**
     * <p>The file information, formatted as a JSON string. This parameter is required when creating a new media asset. The Type field is required and valid values are video, audio, and image. Optional fields include Name (file name), Ext (file name extension without the dot), and Size (file size in bytes). This parameter can be omitted when overwriting an existing media asset (Overwrite=true). If omitted, the original media asset type and source file name extension are used.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Type&quot;:&quot;video&quot;,&quot;Name&quot;:&quot;demo.mp4&quot;,&quot;Ext&quot;:&quot;mp4&quot;,&quot;Size&quot;:10485760}</p>
     */
    @NameInMap("FileInfo")
    public String fileInfo;

    /**
     * <p>The ID of the existing media asset. This parameter is required when Overwrite is set to true for overwriting an existing media asset. When CredentialType is set to UPLOAD_TICKET, this parameter indicates a ticket exchange. Do not specify this parameter in other credential modes.</p>
     * 
     * <strong>example:</strong>
     * <p>b7e94fc0e*****6e7c5486601</p>
     */
    @NameInMap("MediaId")
    public String mediaId;

    /**
     * <p>The media metadata, formatted as a JSON string. This parameter is required when creating a new media asset. It can include the following fields: Title (title, defaults to FileInfo.Name if not specified), Description, CateId (category ID), Tags (comma-separated), BusinessType (falls back to general for invalid values), CoverURL, DynamicMetaData (JSON string, such as ProductionId), ReferenceId (external reference ID), and RegisterConfig (object containing SearchLibName to specify the search library). This parameter can be omitted when overwriting an existing media asset.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Title&quot;:&quot;demo&quot;,&quot;Description&quot;:&quot;test&quot;,&quot;Tags&quot;:&quot;test,demo&quot;,&quot;BusinessType&quot;:&quot;general&quot;,&quot;DynamicMetaData&quot;:&quot;{&quot;ProductionId&quot;:&quot;pd_123456&quot;}&quot;}</p>
     */
    @NameInMap("MediaMetaData")
    public String mediaMetaData;

    /**
     * <p>Specifies whether to overwrite the existing media asset. Default value: false. If this parameter is set to true, MediaId is required. The original media asset is reset by clearing old files, snapshots, and analysis artifacts, and its status is set to uploading. Then, credentials are reissued as if it were the first upload.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Overwrite")
    public Boolean overwrite;

    /**
     * <p>The project ID. This parameter has the highest priority and is written to dynamicMetaData.ProductionId, overwriting the value with the same name in DynamicMetaData. It is automatically paired with the default folder fd__default. Only the default entity is supported. If a non-default entity is specified, an InvalidParameter error is returned. If this parameter is not specified, the system falls back to retrieving ProductionId from the existing data.</p>
     * 
     * <strong>example:</strong>
     * <p>pd_123456</p>
     */
    @NameInMap("ProjectId")
    public String projectId;

    /**
     * <p>The specified storage location in the bucket.endpoint format. If this parameter is not specified, the default bucket selection policy is used.</p>
     * 
     * <strong>example:</strong>
     * <p>yike-shared-ap-southeast-1-1.oss-ap-southeast-1.aliyuncs.com</p>
     */
    @NameInMap("StorageLocation")
    public String storageLocation;

    /**
     * <p>The custom user data, formatted as a JSON string.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;bizId&quot;:&quot;order-123&quot;}</p>
     */
    @NameInMap("UserData")
    public String userData;

    public static CreateUploadMediaRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateUploadMediaRequest self = new CreateUploadMediaRequest();
        return TeaModel.build(map, self);
    }

    public CreateUploadMediaRequest setBizConfig(String bizConfig) {
        this.bizConfig = bizConfig;
        return this;
    }
    public String getBizConfig() {
        return this.bizConfig;
    }

    public CreateUploadMediaRequest setCredentialType(String credentialType) {
        this.credentialType = credentialType;
        return this;
    }
    public String getCredentialType() {
        return this.credentialType;
    }

    public CreateUploadMediaRequest setEntityId(String entityId) {
        this.entityId = entityId;
        return this;
    }
    public String getEntityId() {
        return this.entityId;
    }

    public CreateUploadMediaRequest setFileInfo(String fileInfo) {
        this.fileInfo = fileInfo;
        return this;
    }
    public String getFileInfo() {
        return this.fileInfo;
    }

    public CreateUploadMediaRequest setMediaId(String mediaId) {
        this.mediaId = mediaId;
        return this;
    }
    public String getMediaId() {
        return this.mediaId;
    }

    public CreateUploadMediaRequest setMediaMetaData(String mediaMetaData) {
        this.mediaMetaData = mediaMetaData;
        return this;
    }
    public String getMediaMetaData() {
        return this.mediaMetaData;
    }

    public CreateUploadMediaRequest setOverwrite(Boolean overwrite) {
        this.overwrite = overwrite;
        return this;
    }
    public Boolean getOverwrite() {
        return this.overwrite;
    }

    public CreateUploadMediaRequest setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

    public CreateUploadMediaRequest setStorageLocation(String storageLocation) {
        this.storageLocation = storageLocation;
        return this;
    }
    public String getStorageLocation() {
        return this.storageLocation;
    }

    public CreateUploadMediaRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

}
