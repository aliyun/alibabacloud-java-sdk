// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class AddMediaRequest extends TeaModel {
    /**
     * <p>The ID of the category to which the media file belongs. The ID cannot be a negative number.</p>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("CateId")
    public Long cateId;

    /**
     * <p>The URL of the cover image. This is the storage address of the cover image that you want to set. You can obtain the URL by choosing <strong>MPS Console</strong> &gt; <strong>Workflows</strong> &gt; <strong>Media Buckets</strong> or <strong>OSS Console</strong> &gt; <strong>My Access Paths</strong>.</p>
     * <ul>
     * <li>The URL cannot exceed 3,200 bytes in length.</li>
     * <li>The URL must comply with RFC 2396 and be encoded in UTF-8 and URL-encoded. For more information, see <a href="https://help.aliyun.com/document_detail/423796.html">URL encoding</a>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p><a href="http://bucket.oss-cn-hangzhou.aliyuncs.com/example/1.png">http://bucket.oss-cn-hangzhou.aliyuncs.com/example/1.png</a></p>
     */
    @NameInMap("CoverURL")
    public String coverURL;

    /**
     * <p>The description.</p>
     * <ul>
     * <li>The description cannot exceed 1,024 bytes in length.</li>
     * <li>The description must be encoded in UTF-8.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>A test video</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The path of the input file. You can obtain the path from the MPS or OSS console. For detailed trigger rules, see <strong>Workflow trigger matching rules</strong> below.</p>
     * <ul>
     * <li>Only OSS HTTP URLs are supported. CDN URLs and HTTPS URLs are not supported.</li>
     * <li>The URL cannot exceed 3,200 bytes in length.</li>
     * <li>The URL must comply with RFC 2396 and be encoded in UTF-8 and URL-encoded. For more information, see <a href="https://help.aliyun.com/document_detail/423796.html">URL encoding</a>.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://bucket.oss-cn-hangzhou.aliyuncs.com/A/B/C/test.mp4">http://bucket.oss-cn-hangzhou.aliyuncs.com/A/B/C/test.mp4</a></p>
     */
    @NameInMap("FileURL")
    public String fileURL;

    /**
     * <p>Specifies whether to check whether the specified workflow supports the input path. We recommend that you set this parameter to true to avoid errors caused by incorrect paths. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: checks the input path.</p>
     * </li>
     * <li><p><strong>false</strong>: does not check the input path.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("InputUnbind")
    public Boolean inputUnbind;

    /**
     * <p>The ID of the media workflow. You can obtain the ID from the MPS console or by calling the <a href="https://help.aliyun.com/document_detail/44437.html">Add a media workflow</a> operation.</p>
     * <blockquote>
     * <ul>
     * <li>The task for this parameter is an <a href="https://help.aliyun.com/document_detail/3027615.html">asynchronous task</a>. After the task is submitted, it is not completed immediately but queued for asynchronous execution in the background.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>07da6c65da7f458997336e0de192****</p>
     */
    @NameInMap("MediaWorkflowId")
    public String mediaWorkflowId;

    /**
     * <p>The custom user data of the media workflow.</p>
     * <ul>
     * <li>The data cannot exceed 1,024 bytes in length.</li>
     * <li>The data must be encoded in UTF-8.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("MediaWorkflowUserData")
    public String mediaWorkflowUserData;

    /**
     * <p>The override parameters.</p>
     * <ul>
     * <li>Example 1: Override subtitles for HLS packaging: <code>{&quot;WebVTTSubtitleOverrides&quot;,[{&quot;RefActivityName&quot;:&quot;subtitleNode&quot;,&quot;WebVTTSubtitleURL&quot;:&quot;http://test.oss-cn-hangzhou.aliyuncs.com/example1.vtt&quot;}]}</code>.</li>
     * <li>Example 2: Override subtitles for DASH packaging: <code>{&quot;subtitleTransNodeName&quot;:{&quot;InputConfig&quot;:{&quot;Format&quot;:&quot;stl&quot;,&quot;InputFile&quot;:{&quot;URL&quot;:&quot;http://subtitleBucket.oss-cn-hangzhou.aliyuncs.com/package/example/CENG.stl&quot;}}}}</code>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{“subtitleTransNodeName”:{“InputConfig”:{“Format”:”stl”,”InputFile”:{“URL”:”<a href="http://exampleBucket.oss-cn-hangzhou.aliyuncs.com/package/example/CENG.stl%22%7D%7D%7D%7D">http://exampleBucket.oss-cn-hangzhou.aliyuncs.com/package/example/CENG.stl&quot;}}}}</a></p>
     */
    @NameInMap("OverrideParams")
    public String overrideParams;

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
     * <blockquote>
     * <p>In ApsaraVideo Media Processing, each tag of a media file is independent. You can search the Media Library to find all media files that have the same tag.</p>
     * </blockquote>
     * <ul>
     * <li><p>Separate multiple tags with commas (,). You can specify up to 16 tags.</p>
     * </li>
     * <li><p>A single tag cannot exceed 32 bytes in length.</p>
     * </li>
     * <li><p>The tags must be encoded in UTF-8.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>tag1,tag2</p>
     */
    @NameInMap("Tags")
    public String tags;

    /**
     * <p>The title of the media file.</p>
     * <ul>
     * <li>The title cannot exceed 128 bytes in length.</li>
     * <li>The title must be encoded in UTF-8.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>mytest</p>
     */
    @NameInMap("Title")
    public String title;

    public static AddMediaRequest build(java.util.Map<String, ?> map) throws Exception {
        AddMediaRequest self = new AddMediaRequest();
        return TeaModel.build(map, self);
    }

    public AddMediaRequest setCateId(Long cateId) {
        this.cateId = cateId;
        return this;
    }
    public Long getCateId() {
        return this.cateId;
    }

    public AddMediaRequest setCoverURL(String coverURL) {
        this.coverURL = coverURL;
        return this;
    }
    public String getCoverURL() {
        return this.coverURL;
    }

    public AddMediaRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public AddMediaRequest setFileURL(String fileURL) {
        this.fileURL = fileURL;
        return this;
    }
    public String getFileURL() {
        return this.fileURL;
    }

    public AddMediaRequest setInputUnbind(Boolean inputUnbind) {
        this.inputUnbind = inputUnbind;
        return this;
    }
    public Boolean getInputUnbind() {
        return this.inputUnbind;
    }

    public AddMediaRequest setMediaWorkflowId(String mediaWorkflowId) {
        this.mediaWorkflowId = mediaWorkflowId;
        return this;
    }
    public String getMediaWorkflowId() {
        return this.mediaWorkflowId;
    }

    public AddMediaRequest setMediaWorkflowUserData(String mediaWorkflowUserData) {
        this.mediaWorkflowUserData = mediaWorkflowUserData;
        return this;
    }
    public String getMediaWorkflowUserData() {
        return this.mediaWorkflowUserData;
    }

    public AddMediaRequest setOverrideParams(String overrideParams) {
        this.overrideParams = overrideParams;
        return this;
    }
    public String getOverrideParams() {
        return this.overrideParams;
    }

    public AddMediaRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public AddMediaRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public AddMediaRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public AddMediaRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public AddMediaRequest setTags(String tags) {
        this.tags = tags;
        return this;
    }
    public String getTags() {
        return this.tags;
    }

    public AddMediaRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

}
