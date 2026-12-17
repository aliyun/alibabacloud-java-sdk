// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class AddTemplateRequest extends TeaModel {
    /**
     * <p>The audio stream configurations. The value is a JSON object. For more information, see <a href="https://help.aliyun.com/document_detail/29253.html">Audio details</a>.</p>
     * <blockquote>
     * <p>If you do not configure the Audio parameter, the transcoded output does not include the audio stream. To retain the audio stream, you must configure this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Codec&quot;:&quot;H.264&quot;,&quot;Samplerate&quot;:&quot;44100&quot;,&quot;Bitrate&quot;:&quot;500&quot;,&quot;Channels&quot;:&quot;2&quot;}</p>
     */
    @NameInMap("Audio")
    public String audio;

    /**
     * <p>The container. The value is a JSON object that contains the Format parameter, which specifies the container format. If you do not configure the Container parameter, the default output format is MP4. To use other formats, you must configure this parameter. For more information, see <a href="https://help.aliyun.com/document_detail/29253.html">Container details</a>.</p>
     * <ul>
     * <li><p>Default value: MP4.</p>
     * </li>
     * <li><p>Video transcoding supports FLV, MP4, HLS (M3U8+TS), and MPEG-DASH (MPD+fMP4).</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>If the container format is FLV, the video codec cannot be set to H.265.</p>
     * </blockquote>
     * <ul>
     * <li><p>Audio transcoding supports MP3, MP4, OGG, FLAC, and M4A.</p>
     * </li>
     * <li><p>Images support GIF and WebP.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>If the container format is GIF, the video codec can only be set to GIF. If the container format is WebP, the video codec can only be set to WebP.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Format&quot;:&quot;mp4&quot;}</p>
     */
    @NameInMap("Container")
    public String container;

    /**
     * <p>The segment configurations. The value is a JSON object. For more information, see <a href="https://help.aliyun.com/document_detail/29253.html">MuxConfig details</a>. If you do not configure the MuxConfig parameter, the transcoded output is not segmented. To segment the output, you must configure this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Segment&quot;:{&quot;Duration&quot;:&quot;10&quot;}}</p>
     */
    @NameInMap("MuxConfig")
    public String muxConfig;

    /**
     * <p>The name of the template. The maximum length is 128 bytes.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>mps-example</p>
     */
    @NameInMap("Name")
    public String name;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The general transcoding configurations. The value is a JSON object. For more information, see <a href="https://help.aliyun.com/document_detail/29253.html">TransConfig details</a>. If you do not configure the TransConfig parameter, all transcoding configurations use default values. If the default values do not meet your transcoding requirements, you must configure this parameter as needed.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;TransMode&quot;:&quot;onepass&quot;}</p>
     */
    @NameInMap("TransConfig")
    public String transConfig;

    /**
     * <p>The video stream configurations. The value is a JSON object. For more information, see <a href="https://help.aliyun.com/document_detail/29253.html">Video details</a>.</p>
     * <blockquote>
     * <p>If you do not configure the Video parameter, the transcoded output does not include the video stream. To retain the video stream, you must configure this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Codec&quot;:&quot;H.264&quot;,&quot;Profile&quot;:&quot;high&quot;,&quot;Bitrate&quot;:&quot;500&quot;,&quot;Crf&quot;:&quot;15&quot;,&quot;Width&quot;:&quot;256&quot;,&quot;Height&quot;:&quot;800&quot;,&quot;Fps&quot;:&quot;25&quot;,&quot;Gop&quot;:&quot;10s&quot;}</p>
     */
    @NameInMap("Video")
    public String video;

    public static AddTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        AddTemplateRequest self = new AddTemplateRequest();
        return TeaModel.build(map, self);
    }

    public AddTemplateRequest setAudio(String audio) {
        this.audio = audio;
        return this;
    }
    public String getAudio() {
        return this.audio;
    }

    public AddTemplateRequest setContainer(String container) {
        this.container = container;
        return this;
    }
    public String getContainer() {
        return this.container;
    }

    public AddTemplateRequest setMuxConfig(String muxConfig) {
        this.muxConfig = muxConfig;
        return this;
    }
    public String getMuxConfig() {
        return this.muxConfig;
    }

    public AddTemplateRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public AddTemplateRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public AddTemplateRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public AddTemplateRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public AddTemplateRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public AddTemplateRequest setTransConfig(String transConfig) {
        this.transConfig = transConfig;
        return this;
    }
    public String getTransConfig() {
        return this.transConfig;
    }

    public AddTemplateRequest setVideo(String video) {
        this.video = video;
        return this;
    }
    public String getVideo() {
        return this.video;
    }

}
