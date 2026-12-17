// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vod20170321.models;

import com.aliyun.tea.*;

public class SubmitAIImageAuditJobRequest extends TeaModel {
    /**
     * <p>The image review engine. If this parameter is not specified, MTS review is used. If you set this parameter to <code>GreenEnhanced</code>, Content Moderation Enhanced Edition is used.</p>
     * 
     * <strong>example:</strong>
     * <p>GreenEnhanced</p>
     */
    @NameInMap("CensorProvider")
    public String censorProvider;

    /**
     * <p>The image review service name when you use Content Moderation Enhanced Edition for review. If this parameter is not specified, <code>baselineCheck</code> (general baseline check) is used.</p>
     * 
     * <strong>example:</strong>
     * <p>baselineCheck</p>
     */
    @NameInMap("ImageService")
    public String imageService;

    /**
     * <p>The configuration information of the review task.</p>
     * <ul>
     * <li>Other configuration items for the review task. Currently, only the ResourceType field is supported. This field specifies the media file type, and the review standards and rules can be adjusted based on the type.</li>
     * <li>ResourceType usage instructions: Only letters, digits, and underscores are allowed.</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>You can customize the ResourceType field based on the usage instructions. After customization, <a href="https://yida.alibaba-inc.com/o/ticketapply">fill out the Yida form</a> and commit it to Alibaba Cloud for spooling before the changes take effect.</li>
     * <li>To adjust the review standards and rules for a specific ResourceType, <a href="https://yida.alibaba-inc.com/o/ticketapply">fill out the Yida form</a> to request technical support.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{&quot;ResourceType&quot;:&quot;****_short_video&quot;}</p>
     */
    @NameInMap("MediaAuditConfiguration")
    public String mediaAuditConfiguration;

    /**
     * <p>The image ID.</p>
     * <p>The unique identifier of the image returned after the image is uploaded to ApsaraVideo VOD.</p>
     * <p>Before uploading the image, call the <a href="~~CreateUploadImage~~">CreateUploadImage</a> operation to obtain the upload URL and credential, and then upload the file. The CreateUploadImage operation only retrieves the upload URL and credential and does not upload the file.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>f1aa3024aee64*****6dc8ca20dbc320</p>
     */
    @NameInMap("MediaId")
    public String mediaId;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public String ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public String resourceOwnerId;

    /**
     * <p>The image review parameters passed to Content Moderation Enhanced Edition, in JSON string format. You can use <code>dataId</code> to identify the image to be reviewed. ApsaraVideo VOD automatically populates <code>imageUrl</code> and overwrites any passed value with the same name. If JSON parsing fails, the system ignores the custom parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;dataId&quot;:&quot;image-audit-001&quot;}</p>
     */
    @NameInMap("ServiceParameters")
    public String serviceParameters;

    /**
     * <p>The AI template ID. You can obtain the ID by using one of the following methods:</p>
     * <ul>
     * <li>Call the <a href="https://help.aliyun.com/document_detail/102930.html">Add an AI template</a> operation. The AI template ID is the value of the TemplateId response parameter.</li>
     * <li>After the AI template is added, call the <a href="https://help.aliyun.com/document_detail/102936.html">Query AI templates</a> operation to query the AI template ID. The ID is the value of the TemplateId response parameter.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>a07a7f7d7d10eb9fd999e56ecc****</p>
     */
    @NameInMap("TemplateId")
    public String templateId;

    public static SubmitAIImageAuditJobRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitAIImageAuditJobRequest self = new SubmitAIImageAuditJobRequest();
        return TeaModel.build(map, self);
    }

    public SubmitAIImageAuditJobRequest setCensorProvider(String censorProvider) {
        this.censorProvider = censorProvider;
        return this;
    }
    public String getCensorProvider() {
        return this.censorProvider;
    }

    public SubmitAIImageAuditJobRequest setImageService(String imageService) {
        this.imageService = imageService;
        return this;
    }
    public String getImageService() {
        return this.imageService;
    }

    public SubmitAIImageAuditJobRequest setMediaAuditConfiguration(String mediaAuditConfiguration) {
        this.mediaAuditConfiguration = mediaAuditConfiguration;
        return this;
    }
    public String getMediaAuditConfiguration() {
        return this.mediaAuditConfiguration;
    }

    public SubmitAIImageAuditJobRequest setMediaId(String mediaId) {
        this.mediaId = mediaId;
        return this;
    }
    public String getMediaId() {
        return this.mediaId;
    }

    public SubmitAIImageAuditJobRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public SubmitAIImageAuditJobRequest setOwnerId(String ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public String getOwnerId() {
        return this.ownerId;
    }

    public SubmitAIImageAuditJobRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public SubmitAIImageAuditJobRequest setResourceOwnerId(String resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public String getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public SubmitAIImageAuditJobRequest setServiceParameters(String serviceParameters) {
        this.serviceParameters = serviceParameters;
        return this;
    }
    public String getServiceParameters() {
        return this.serviceParameters;
    }

    public SubmitAIImageAuditJobRequest setTemplateId(String templateId) {
        this.templateId = templateId;
        return this;
    }
    public String getTemplateId() {
        return this.templateId;
    }

}
