// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vod20170321.models;

import com.aliyun.tea.*;

public class GetMediaConvertTemplateGroupResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>25818875-5F78-4AF6-D7393642CA58****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The transcoding template group information.</p>
     */
    @NameInMap("TranscodeTemplateGroup")
    public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroup transcodeTemplateGroup;

    public static GetMediaConvertTemplateGroupResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMediaConvertTemplateGroupResponseBody self = new GetMediaConvertTemplateGroupResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMediaConvertTemplateGroupResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetMediaConvertTemplateGroupResponseBody setTranscodeTemplateGroup(GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroup transcodeTemplateGroup) {
        this.transcodeTemplateGroup = transcodeTemplateGroup;
        return this;
    }
    public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroup getTranscodeTemplateGroup() {
        return this.transcodeTemplateGroup;
    }

    public static class GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList extends TeaModel {
        /**
         * <p>The transcoding parameters for the audio stream. The value is a JSON string that includes parameters such as Codec (default value: AAC), Bitrate, Samplerate, and Channels.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Codec&quot;:&quot;AAC&quot;,&quot;Bitrate&quot;:&quot;128&quot;,&quot;Samplerate&quot;:&quot;44100&quot;}</p>
         */
        @NameInMap("Audio")
        public String audio;

        /**
         * <p>The container format configuration. The value is a JSON string that contains the Format parameter. Valid values of Format: mp4, m3u8, and mpd.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Format&quot;:&quot;m3u8&quot;}</p>
         */
        @NameInMap("Container")
        public String container;

        /**
         * <p>The definition identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>HD</p>
         */
        @NameInMap("Definition")
        public String definition;

        /**
         * <p>The encryption configuration. The value is a JSON string that includes parameters such as EncryptType and EncryptConfig.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;EncryptType&quot;:&quot;Private&quot;}</p>
         */
        @NameInMap("EncryptSetting")
        public String encryptSetting;

        /**
         * <p>The muxing parameters. The value is a JSON string. When you generate an M3U8 file, you can set the segment duration by using the Segment.Duration parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Segment&quot;:{&quot;Duration&quot;:&quot;10&quot;}}</p>
         */
        @NameInMap("MuxConfig")
        public String muxConfig;

        /**
         * <p>The packaging configuration. The value is a JSON string that is used for video and subtitle packaging templates and includes parameters such as PackageType.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;PackageType&quot;:&quot;HLSPackage&quot;}</p>
         */
        @NameInMap("PackageSetting")
        public String packageSetting;

        /**
         * <p>The list of subtitle configurations. The value is an array of JSON strings.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Language&quot;:&quot;eng&quot;}]</p>
         */
        @NameInMap("SubtitleList")
        public String subtitleList;

        /**
         * <p>The name of the transcoding template.</p>
         * 
         * <strong>example:</strong>
         * <p>hd-720p</p>
         */
        @NameInMap("TemplateName")
        public String templateName;

        /**
         * <p>The general transcoding configuration. The value is a JSON string that includes parameters such as TransMode.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;TransMode&quot;:&quot;ONE&quot;}</p>
         */
        @NameInMap("TransConfig")
        public String transConfig;

        /**
         * <p>The ID of the transcoding template.</p>
         * 
         * <strong>example:</strong>
         * <p>4c71a339fe52b4fa6f4527****</p>
         */
        @NameInMap("TranscodeTemplateId")
        public String transcodeTemplateId;

        /**
         * <p>The template type. Valid values: <strong>Normal</strong>: regular transcoding template. <strong>VideoPackage</strong>: video packaging template. <strong>SubtitlePackage</strong>: subtitle packaging template.</p>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The transcoding parameters for the video stream. The value is a JSON string that includes parameters such as Codec (default value: H.264), Bitrate, Width, Height, and Fps.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Codec&quot;:&quot;H.264&quot;,&quot;Bitrate&quot;:&quot;2000&quot;,&quot;Width&quot;:&quot;1280&quot;,&quot;Height&quot;:&quot;720&quot;}</p>
         */
        @NameInMap("Video")
        public String video;

        /**
         * <p>The list of watermark template IDs.</p>
         */
        @NameInMap("WatermarkIds")
        public java.util.List<String> watermarkIds;

        public static GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList build(java.util.Map<String, ?> map) throws Exception {
            GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList self = new GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList();
            return TeaModel.build(map, self);
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList setAudio(String audio) {
            this.audio = audio;
            return this;
        }
        public String getAudio() {
            return this.audio;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList setContainer(String container) {
            this.container = container;
            return this;
        }
        public String getContainer() {
            return this.container;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList setDefinition(String definition) {
            this.definition = definition;
            return this;
        }
        public String getDefinition() {
            return this.definition;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList setEncryptSetting(String encryptSetting) {
            this.encryptSetting = encryptSetting;
            return this;
        }
        public String getEncryptSetting() {
            return this.encryptSetting;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList setMuxConfig(String muxConfig) {
            this.muxConfig = muxConfig;
            return this;
        }
        public String getMuxConfig() {
            return this.muxConfig;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList setPackageSetting(String packageSetting) {
            this.packageSetting = packageSetting;
            return this;
        }
        public String getPackageSetting() {
            return this.packageSetting;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList setSubtitleList(String subtitleList) {
            this.subtitleList = subtitleList;
            return this;
        }
        public String getSubtitleList() {
            return this.subtitleList;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList setTemplateName(String templateName) {
            this.templateName = templateName;
            return this;
        }
        public String getTemplateName() {
            return this.templateName;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList setTransConfig(String transConfig) {
            this.transConfig = transConfig;
            return this;
        }
        public String getTransConfig() {
            return this.transConfig;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList setTranscodeTemplateId(String transcodeTemplateId) {
            this.transcodeTemplateId = transcodeTemplateId;
            return this;
        }
        public String getTranscodeTemplateId() {
            return this.transcodeTemplateId;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList setVideo(String video) {
            this.video = video;
            return this;
        }
        public String getVideo() {
            return this.video;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList setWatermarkIds(java.util.List<String> watermarkIds) {
            this.watermarkIds = watermarkIds;
            return this;
        }
        public java.util.List<String> getWatermarkIds() {
            return this.watermarkIds;
        }

    }

    public static class GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroup extends TeaModel {
        /**
         * <p>The application ID. Default value: <strong>app-1000000</strong>. For more information, see <a href="https://help.aliyun.com/document_detail/113600.html">Multi-application</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>app-****</p>
         */
        @NameInMap("AppId")
        public String appId;

        /**
         * <p>The creation time. The time follows the yyyy-MM-ddTHH:mm:ssZ format and is in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-10T08:00:00Z</p>
         */
        @NameInMap("CreationTime")
        public String creationTime;

        /**
         * <p>The group-level configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;AutoStreamName&quot;:&quot;{RunId}_master&quot;}</p>
         */
        @NameInMap("GroupConfig")
        public String groupConfig;

        /**
         * <p>The modification time. The time follows the yyyy-MM-ddTHH:mm:ssZ format and is in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-10T08:00:00Z</p>
         */
        @NameInMap("ModifyTime")
        public String modifyTime;

        /**
         * <p>The name of the transcoding template group.</p>
         * 
         * <strong>example:</strong>
         * <p>mcTemplateGroup</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The type of the template group, which is determined by the purpose of the first template in the group. Valid values:</p>
         * <ul>
         * <li><strong>Normal</strong>: regular transcoding template group</li>
         * <li><strong>VideoPackage</strong>: video packaging template group</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        @NameInMap("TemplateType")
        public String templateType;

        /**
         * <p>The ID of the transcoding template group.</p>
         * 
         * <strong>example:</strong>
         * <p>4c71a339fe52b4fa6f4527****</p>
         */
        @NameInMap("TranscodeTemplateGroupId")
        public String transcodeTemplateGroupId;

        /**
         * <p>The list of transcoding template configurations.</p>
         */
        @NameInMap("TranscodeTemplateList")
        public java.util.List<GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList> transcodeTemplateList;

        public static GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroup build(java.util.Map<String, ?> map) throws Exception {
            GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroup self = new GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroup();
            return TeaModel.build(map, self);
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroup setAppId(String appId) {
            this.appId = appId;
            return this;
        }
        public String getAppId() {
            return this.appId;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroup setCreationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public String getCreationTime() {
            return this.creationTime;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroup setGroupConfig(String groupConfig) {
            this.groupConfig = groupConfig;
            return this;
        }
        public String getGroupConfig() {
            return this.groupConfig;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroup setModifyTime(String modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public String getModifyTime() {
            return this.modifyTime;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroup setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroup setTemplateType(String templateType) {
            this.templateType = templateType;
            return this;
        }
        public String getTemplateType() {
            return this.templateType;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroup setTranscodeTemplateGroupId(String transcodeTemplateGroupId) {
            this.transcodeTemplateGroupId = transcodeTemplateGroupId;
            return this;
        }
        public String getTranscodeTemplateGroupId() {
            return this.transcodeTemplateGroupId;
        }

        public GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroup setTranscodeTemplateList(java.util.List<GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList> transcodeTemplateList) {
            this.transcodeTemplateList = transcodeTemplateList;
            return this;
        }
        public java.util.List<GetMediaConvertTemplateGroupResponseBodyTranscodeTemplateGroupTranscodeTemplateList> getTranscodeTemplateList() {
            return this.transcodeTemplateList;
        }

    }

}
