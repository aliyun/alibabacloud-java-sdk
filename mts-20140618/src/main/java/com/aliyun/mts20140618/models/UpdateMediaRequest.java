// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class UpdateMediaRequest extends TeaModel {
    /**
     * <p>The category ID. The value must be an integer.</p>
     * <ul>
     * <li>If you do not specify this parameter, the field is cleared.</li>
     * <li>The value cannot be a negative number.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CateId")
    public Long cateId;

    /**
     * <p>The URL of the cover image. This is the storage address of the cover image that you want to set. You can obtain the address from the <strong>MPS console</strong> &gt; <strong>workflow management</strong> &gt; <strong>media bucket</strong> or the <strong>OSS console</strong> &gt; <strong>my access paths</strong>.</p>
     * <ul>
     * <li>The value can be up to 3,200 bytes in size.</li>
     * <li>The URL must comply with RFC 2396 (UTF-8 encoded and URL-encoded). For more information, see <a href="https://help.aliyun.com/document_detail/423796.html">URL encoding description</a>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p><a href="http://example-bucket-****.oss-cn-hangzhou.aliyuncs.com/test****.jpg">http://example-bucket-****.oss-cn-hangzhou.aliyuncs.com/test****.jpg</a></p>
     */
    @NameInMap("CoverURL")
    public String coverURL;

    /**
     * <p>The description of the media file. Chinese characters, English letters, and digits are supported.</p>
     * <ul>
     * <li>If you do not specify this parameter, the field is cleared.</li>
     * <li>The value must be UTF-8 encoded and can be up to 1,024 bytes in size.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>example description</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The ID of the media file whose basic information you want to update. You can obtain the ID from the <strong>MPS console</strong> &gt; <strong>media management</strong> &gt; <strong>media list</strong>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>3e1cd21131a94525be55acf65888****</p>
     */
    @NameInMap("MediaId")
    public String mediaId;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The list of tags.</p>
     * <ul>
     * <li>Separate multiple tags with commas (,). You can specify up to 16 tags.</li>
     * <li>Each tag can be up to 32 bytes in size.</li>
     * <li>The value must be UTF-8 encoded.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>tag1,tag2</p>
     */
    @NameInMap("Tags")
    public String tags;

    /**
     * <p>The title of the media file. Chinese characters, English letters, and digits are supported.</p>
     * <ul>
     * <li>If you do not specify this parameter, the field is cleared.</li>
     * <li>The value must be UTF-8 encoded and can be up to 128 bytes in size.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>hello</p>
     */
    @NameInMap("Title")
    public String title;

    public static UpdateMediaRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateMediaRequest self = new UpdateMediaRequest();
        return TeaModel.build(map, self);
    }

    public UpdateMediaRequest setCateId(Long cateId) {
        this.cateId = cateId;
        return this;
    }
    public Long getCateId() {
        return this.cateId;
    }

    public UpdateMediaRequest setCoverURL(String coverURL) {
        this.coverURL = coverURL;
        return this;
    }
    public String getCoverURL() {
        return this.coverURL;
    }

    public UpdateMediaRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateMediaRequest setMediaId(String mediaId) {
        this.mediaId = mediaId;
        return this;
    }
    public String getMediaId() {
        return this.mediaId;
    }

    public UpdateMediaRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public UpdateMediaRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public UpdateMediaRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public UpdateMediaRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public UpdateMediaRequest setTags(String tags) {
        this.tags = tags;
        return this;
    }
    public String getTags() {
        return this.tags;
    }

    public UpdateMediaRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

}
