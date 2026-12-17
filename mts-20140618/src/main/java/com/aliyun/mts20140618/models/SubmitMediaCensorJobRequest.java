// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class SubmitMediaCensorJobRequest extends TeaModel {
    /**
     * <p>The string.</p>
     * 
     * <strong>example:</strong>
     * <p>hello world</p>
     */
    @NameInMap("Barrages")
    public String barrages;

    /**
     * <p>The OSS files of cover images. You can obtain the files from <strong>ApsaraVideo Media Processing console</strong> &gt; <strong>Media Management</strong> &gt; <strong>Media Library</strong>. A maximum of five cover images are supported. This is a JSON array.</p>
     * <ul>
     * <li><p>Bucket: The name of the OSS bucket for the input file.</p>
     * </li>
     * <li><p>Location: The OSS region, which must be the same as the region of the ApsaraVideo Media Processing service.</p>
     * </li>
     * <li><p>Object: The OSS object to be moderated.</p>
     * <blockquote>
     * <p>The Object value cannot start with a forward slash (/). Otherwise, the API call fails.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Bucket&quot;:&quot;example-bucket-<strong><strong>&quot;,&quot;Location&quot;:&quot;oss-cn-shanghai&quot;,&quot;Object&quot;:&quot;example-</strong></strong>.jpeg&quot;}]</p>
     */
    @NameInMap("CoverImages")
    public String coverImages;

    /**
     * <p>The video description. The maximum length is 128 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>example description</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The URL of the video.</p>
     */
    @NameInMap("ExternalUrl")
    public String externalUrl;

    /**
     * <p>The OSS address of the media file to be moderated. Video files and audio files are supported. You can obtain the address from <strong>ApsaraVideo Media Processing console</strong> &gt; <strong>Media Management</strong> &gt; <strong>Media Library</strong>. To moderate image files, use the <code>CoverImage</code> parameter. This is a JSON object. For more information, see <a href="https://help.aliyun.com/document_detail/29253.html">Input</a>.</p>
     * <ul>
     * <li><p>Bucket: The name of the OSS bucket for the input file.</p>
     * </li>
     * <li><p>Location: The OSS region, which must be the same as the region of the ApsaraVideo Media Processing service.</p>
     * </li>
     * <li><p>Object: The OSS object to be moderated.</p>
     * <blockquote>
     * <p>The Object value cannot start with a forward slash (/). Otherwise, the API call fails.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Bucket&quot;:&quot;example-bucket-<strong><strong>&quot;,&quot;Location&quot;:&quot;oss-cn-shanghai&quot;,&quot;Object&quot;:&quot;example-</strong></strong>.flv&quot;}</p>
     */
    @NameInMap("Input")
    public String input;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The MPS queue ID, which is used to bindmessage notifications. You can obtain the ID from <strong>ApsaraVideo Media Processing console</strong> &gt; <strong>Global Settings</strong> &gt; <strong>MPS Queue</strong>. If you leave this parameter empty, the default MPS queue is used to run the task. The default MPS queue supports a concurrency of 10. To increase the concurrency, &lt;props=&quot;china&quot;&gt;<a href="https://selfservice.console.aliyun.com/ticket/category/mts/recommend/1186">submit a ticket</a>&lt;props=&quot;intl&quot;&gt;<a href="https://workorder-intl.console.aliyun.com/?spm=5176.12246746.top-nav.ditem-sub.35da7bbcitpQnr#/ticket/createIndex">submit a ticket</a>.</p>
     * <blockquote>
     * <p>MPS queues can be created only in the backend. For related query and update operations, see <a href="https://help.aliyun.com/document_detail/188374.html">UpdatePipeline</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>b22c173cced04565b1f38f1ecc39****</p>
     */
    @NameInMap("PipelineId")
    public String pipelineId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The video title. The maximum length is 64 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>Hello World</p>
     */
    @NameInMap("Title")
    public String title;

    /**
     * <p>The custom user data. The maximum length is 128 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>UserDatatestid-001-****</p>
     */
    @NameInMap("UserData")
    public String userData;

    /**
     * <p>The video moderation configuration and the OSS address for output snapshots. You can obtain the address from <strong>ApsaraVideo Media Processing console</strong> &gt; <strong>Media Management</strong> &gt; <strong>Media Library</strong>.</p>
     * <p>JSON object.</p>
     * <ul>
     * <li><p>OutputFile:</p>
     * <ul>
     * <li>Bucket: The name of the OSS bucket for the output file.</li>
     * <li>Location: The OSS region, which must be the same as the region of the ApsaraVideo Media Processing service.</li>
     * <li>Object: The OSS object to be moderated. {Count} is the placeholder for the sequence number of captured frames.</li>
     * </ul>
     * <p> The detailed moderation results are saved in the same folder as OutputFile, named {jobId}.output. For the specific field format of the output file, see <a href="https://help.aliyun.com/document_detail/609186.html">Content moderation result file fields</a>.</p>
     * </li>
     * <li><p>StoreVideoTimeline: Specifies whether to output a <code>{jobId}.video_timeline</code> file and store it in OSS. Set the value to true to output the file or false to skip the output. If you leave this parameter empty, the file is not output by default. For the file format, see <a href="https://help.aliyun.com/document_detail/91779.html">QueryMediaCensorJobDetail (videoTimeline example)</a>.</p>
     * </li>
     * <li><p>SaveType: The output mode. Set the value to abnormal to output only problematic frames, or all to output all frames.</p>
     * </li>
     * <li><p>Biztype: The moderation template. The default template is common. If you leave this parameter empty, common is used by default. To customize a moderation template, submit a ticket and then enter the user UID in this field.</p>
     * </li>
     * <li><p>Scene: The detection scenario. You can select detection scenarios. If you leave this parameter empty, terrorism and pornography detection are used by default. Available scenarios:</p>
     * <ul>
     * <li><p>porn: Pornography detection</p>
     * </li>
     * <li><p>terrorism: Terrorism detection</p>
     * </li>
     * <li><p>ad: Image and text violation detection</p>
     * </li>
     * <li><p>live: Undesirable scene detection</p>
     * </li>
     * <li><p>logo: Logo detection</p>
     * </li>
     * <li><p>audio: Audio anti-spam detection</p>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * <blockquote>
     * <p>For input files with audio tracks, the audio scenario performs audio moderation. Do not specify audio for input files without audio tracks.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Scenes&quot; : [&quot;porn&quot;], &quot;OutputFile&quot;:{&quot;Bucket&quot;: &quot;example-001&quot;,&quot;Location&quot;: &quot;oss-cn-hangzhou&quot;,&quot;Object&quot;: &quot;test/example-{Count}.jpg&quot;},&quot;SaveType&quot; : &quot;abnormal&quot;,&quot;BizType&quot;:&quot;common&quot;}</p>
     */
    @NameInMap("VideoCensorConfig")
    public String videoCensorConfig;

    public static SubmitMediaCensorJobRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitMediaCensorJobRequest self = new SubmitMediaCensorJobRequest();
        return TeaModel.build(map, self);
    }

    public SubmitMediaCensorJobRequest setBarrages(String barrages) {
        this.barrages = barrages;
        return this;
    }
    public String getBarrages() {
        return this.barrages;
    }

    public SubmitMediaCensorJobRequest setCoverImages(String coverImages) {
        this.coverImages = coverImages;
        return this;
    }
    public String getCoverImages() {
        return this.coverImages;
    }

    public SubmitMediaCensorJobRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public SubmitMediaCensorJobRequest setExternalUrl(String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }
    public String getExternalUrl() {
        return this.externalUrl;
    }

    public SubmitMediaCensorJobRequest setInput(String input) {
        this.input = input;
        return this;
    }
    public String getInput() {
        return this.input;
    }

    public SubmitMediaCensorJobRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public SubmitMediaCensorJobRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public SubmitMediaCensorJobRequest setPipelineId(String pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }
    public String getPipelineId() {
        return this.pipelineId;
    }

    public SubmitMediaCensorJobRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public SubmitMediaCensorJobRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public SubmitMediaCensorJobRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public SubmitMediaCensorJobRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

    public SubmitMediaCensorJobRequest setVideoCensorConfig(String videoCensorConfig) {
        this.videoCensorConfig = videoCensorConfig;
        return this;
    }
    public String getVideoCensorConfig() {
        return this.videoCensorConfig;
    }

}
