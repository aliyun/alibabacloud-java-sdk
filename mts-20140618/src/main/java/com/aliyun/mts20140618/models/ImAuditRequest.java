// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class ImAuditRequest extends TeaModel {
    /**
     * <p>The business type. Default value: public configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>139440480445****</p>
     */
    @NameInMap("BizType")
    public String bizType;

    /**
     * <p>The JSON array of text content. This is a user-defined array. By default, a maximum of five text segments are processed. Each text segment can contain up to 10,000 characters, including punctuation marks. Specify at least one of the Images and Contents parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;Hello&quot;,&quot;Who are you&quot;,&quot;Where am I&quot;]</p>
     */
    @NameInMap("Contents")
    public String contents;

    /**
     * <p>The JSON array of image URLs. By default, a maximum of five images are processed. You can obtain the URLs by choosing <strong>MPS console</strong> &gt; <strong>media management</strong> &gt; <strong>media list</strong>. Specify at least one of the Images and Contents parameters. The image files to be moderated must meet the following limits. Otherwise, the job may fail:</p>
     * <ul>
     * <li><p>The size of an image does not exceed 20 MB, the height or width does not exceed 30,000 pixels, and the total number of pixels does not exceed 250 million.</p>
     * </li>
     * <li><p>(Recommended) The resolution of an image is no less than 256 × 256 pixels. A low resolution may affect the moderation results.</p>
     * </li>
     * </ul>
     */
    @NameInMap("Images")
    public String images;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The moderation scenarios. You can specify multiple scenarios and separate them with commas (,). For example, {&quot;porn&quot;,&quot;terrorism&quot;} indicates that the images are moderated for both pornographic content and terrorist and political content. Valid values:</p>
     * <ul>
     * <li><p>porn: intelligent detection of pornographic content in images.</p>
     * </li>
     * <li><p>terrorism: detection of terrorist and political content in images.</p>
     * </li>
     * <li><p>ad: detection of ad violations in images and text.</p>
     * </li>
     * <li><p>qrcode: detection of QR codes in images.</p>
     * </li>
     * <li><p>live: detection of undesirable scenes in images.</p>
     * </li>
     * <li><p>logo: detection of logos in images.</p>
     * </li>
     * <li><p>antispam: text anti-spam. This value applies only to text.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;porn&quot;,&quot;terrorism&quot;,&quot;ad&quot;]</p>
     */
    @NameInMap("Scenes")
    public String scenes;

    public static ImAuditRequest build(java.util.Map<String, ?> map) throws Exception {
        ImAuditRequest self = new ImAuditRequest();
        return TeaModel.build(map, self);
    }

    public ImAuditRequest setBizType(String bizType) {
        this.bizType = bizType;
        return this;
    }
    public String getBizType() {
        return this.bizType;
    }

    public ImAuditRequest setContents(String contents) {
        this.contents = contents;
        return this;
    }
    public String getContents() {
        return this.contents;
    }

    public ImAuditRequest setImages(String images) {
        this.images = images;
        return this;
    }
    public String getImages() {
        return this.images;
    }

    public ImAuditRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public ImAuditRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public ImAuditRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public ImAuditRequest setScenes(String scenes) {
        this.scenes = scenes;
        return this;
    }
    public String getScenes() {
        return this.scenes;
    }

}
