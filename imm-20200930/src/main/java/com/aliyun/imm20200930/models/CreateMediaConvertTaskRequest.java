// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class CreateMediaConvertTaskRequest extends TeaModel {
    /**
     * <p>The index of the primary media file in the concatenation list during media concatenation. The primary media file provides the default transcoding parameters such as resolution and frame rate in Video and Audio. Default value: 0, which aligns with the first media file in the concatenation list.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("AlignmentIndex")
    public Integer alignmentIndex;

    /**
     * <p><strong>Leave this parameter empty unless otherwise required.</strong></p>
     * <p>The chained authorization configurations. For more information, see <a href="https://help.aliyun.com/document_detail/465340.html">Use chained authorization to access resources of other entities</a>.</p>
     */
    @NameInMap("CredentialConfig")
    public CredentialConfig credentialConfig;

    /**
     * <p>The message notification configurations. For more information, click Notification. For the format of asynchronous notification messages, see <a href="https://help.aliyun.com/document_detail/2743997.html">Asynchronous notification message format</a>.</p>
     */
    @NameInMap("Notification")
    public Notification notification;

    /**
     * <p>The name of the project. For more information about how to obtain the project name, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-project</p>
     */
    @NameInMap("ProjectName")
    public String projectName;

    /**
     * <p>The list of media files. If the list contains more than one element, the concatenation feature is enabled. The concatenation order is the same as the order of the input video file URIs.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Sources")
    public java.util.List<CreateMediaConvertTaskRequestSources> sources;

    /**
     * <p>The custom tags used to search and filter asynchronous tasks.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;test&quot;:&quot;val1&quot;}</p>
     */
    @NameInMap("Tags")
    public java.util.Map<String, ?> tags;

    /**
     * <p>The list of media packaging tasks. Input media files are converted and packaged into HLS outputs. Each TargetGroup corresponds to an HLS Master Playlist. Multiple tasks can be configured.</p>
     */
    @NameInMap("TargetGroups")
    public java.util.List<CreateMediaConvertTaskRequestTargetGroups> targetGroups;

    /**
     * <p>The list of media processing tasks. Multiple tasks can be configured.</p>
     */
    @NameInMap("Targets")
    public java.util.List<CreateMediaConvertTaskRequestTargets> targets;

    /**
     * <p>The custom user information. This information is returned in asynchronous message notifications to help you associate and process message notifications in your system. Maximum length: 2048 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;ID&quot;: &quot;testuid&quot;,&quot;Name&quot;: &quot;test-user&quot;,&quot;Avatar&quot;: &quot;<a href="http://test.com/testuid%22%7D">http://test.com/testuid&quot;}</a></p>
     */
    @NameInMap("UserData")
    public String userData;

    public static CreateMediaConvertTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateMediaConvertTaskRequest self = new CreateMediaConvertTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateMediaConvertTaskRequest setAlignmentIndex(Integer alignmentIndex) {
        this.alignmentIndex = alignmentIndex;
        return this;
    }
    public Integer getAlignmentIndex() {
        return this.alignmentIndex;
    }

    public CreateMediaConvertTaskRequest setCredentialConfig(CredentialConfig credentialConfig) {
        this.credentialConfig = credentialConfig;
        return this;
    }
    public CredentialConfig getCredentialConfig() {
        return this.credentialConfig;
    }

    public CreateMediaConvertTaskRequest setNotification(Notification notification) {
        this.notification = notification;
        return this;
    }
    public Notification getNotification() {
        return this.notification;
    }

    public CreateMediaConvertTaskRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public CreateMediaConvertTaskRequest setSources(java.util.List<CreateMediaConvertTaskRequestSources> sources) {
        this.sources = sources;
        return this;
    }
    public java.util.List<CreateMediaConvertTaskRequestSources> getSources() {
        return this.sources;
    }

    public CreateMediaConvertTaskRequest setTags(java.util.Map<String, ?> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.Map<String, ?> getTags() {
        return this.tags;
    }

    public CreateMediaConvertTaskRequest setTargetGroups(java.util.List<CreateMediaConvertTaskRequestTargetGroups> targetGroups) {
        this.targetGroups = targetGroups;
        return this;
    }
    public java.util.List<CreateMediaConvertTaskRequestTargetGroups> getTargetGroups() {
        return this.targetGroups;
    }

    public CreateMediaConvertTaskRequest setTargets(java.util.List<CreateMediaConvertTaskRequestTargets> targets) {
        this.targets = targets;
        return this;
    }
    public java.util.List<CreateMediaConvertTaskRequestTargets> getTargets() {
        return this.targets;
    }

    public CreateMediaConvertTaskRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

    public static class CreateMediaConvertTaskRequestSourcesSubtitles extends TeaModel {
        /**
         * <p>The subtitle language. The reference standard is ISO 639-2. Default value: empty.</p>
         * 
         * <strong>example:</strong>
         * <p>eng</p>
         */
        @NameInMap("Language")
        public String language;

        /**
         * <p>The subtitle delay time, in seconds. Default value: 0.</p>
         * 
         * <strong>example:</strong>
         * <p>10.5</p>
         */
        @NameInMap("TimeOffset")
        public Double timeOffset;

        /**
         * <p>The OSS URL format is <code>oss://${Bucket}/${Object}</code>, where <code>${Bucket}</code> is the name of the OSS bucket in the same area as the current project, and <code>${Object}</code> is the full path of the file including the file name extension.
         * Supported subtitle formats: srt, vtt, mov_text, ass, dvd_sub, and pgs.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://test-bucket/test-object</p>
         */
        @NameInMap("URI")
        public String URI;

        public static CreateMediaConvertTaskRequestSourcesSubtitles build(java.util.Map<String, ?> map) throws Exception {
            CreateMediaConvertTaskRequestSourcesSubtitles self = new CreateMediaConvertTaskRequestSourcesSubtitles();
            return TeaModel.build(map, self);
        }

        public CreateMediaConvertTaskRequestSourcesSubtitles setLanguage(String language) {
            this.language = language;
            return this;
        }
        public String getLanguage() {
            return this.language;
        }

        public CreateMediaConvertTaskRequestSourcesSubtitles setTimeOffset(Double timeOffset) {
            this.timeOffset = timeOffset;
            return this;
        }
        public Double getTimeOffset() {
            return this.timeOffset;
        }

        public CreateMediaConvertTaskRequestSourcesSubtitles setURI(String URI) {
            this.URI = URI;
            return this;
        }
        public String getURI() {
            return this.URI;
        }

    }

    public static class CreateMediaConvertTaskRequestSources extends TeaModel {
        /**
         * <p>The alignment policy for adding audio and video streams. Valid values:</p>
         * <ul>
         * <li>false (default): No alignment.</li>
         * <li>loop: Loops audio and video content for alignment.</li>
         * <li>pad: Aligns video by padding silent frames and black frames.<blockquote>
         * <ul>
         * <li>This parameter is valid only when the Attached parameter is set to true.</li>
         * </ul>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AlignMode")
        public String alignMode;

        /**
         * <p>Specifies whether to add the current source media file as a synchronously played audio or video stream to the output media file. Default value: false.</p>
         * <blockquote>
         * <ul>
         * <li>The Attached parameter of the source pointed to by the AlignmentIndex parameter cannot be set to true.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Attached")
        public Boolean attached;

        /**
         * <p>Specifies whether to disable the audio in the source media file. Valid values:</p>
         * <ul>
         * <li>true: Disabled.</li>
         * <li>false (default): Not disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("DisableAudio")
        public Boolean disableAudio;

        /**
         * <p>Specifies whether to disable the video in the source media file. Valid values:</p>
         * <ul>
         * <li>true: Disabled.</li>
         * <li>false (default): Not disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("DisableVideo")
        public Boolean disableVideo;

        /**
         * <p>The duration of media transcoding, in seconds. Default value: 0, which indicates transcoding until the end of the video.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Duration")
        public Double duration;

        /**
         * <p>The start time of media transcoding, in seconds. Valid values:</p>
         * <ul>
         * <li>0 (default): Transcoding starts from the beginning of the media.</li>
         * <li>n (greater than 0): Transcoding starts n seconds after the beginning of the media.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("StartTime")
        public Double startTime;

        /**
         * <p>The list of subtitles to add. Default value: empty.</p>
         */
        @NameInMap("Subtitles")
        public java.util.List<CreateMediaConvertTaskRequestSourcesSubtitles> subtitles;

        /**
         * <p>The OSS URL format is <code>oss://${Bucket}/${Object}</code>, where <code>${Bucket}</code> is the name of the OSS bucket in the same area as the current project, and <code>${Object}</code> is the full path of the file including the file name extension.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://test-bucket/test-object</p>
         */
        @NameInMap("URI")
        public String URI;

        public static CreateMediaConvertTaskRequestSources build(java.util.Map<String, ?> map) throws Exception {
            CreateMediaConvertTaskRequestSources self = new CreateMediaConvertTaskRequestSources();
            return TeaModel.build(map, self);
        }

        public CreateMediaConvertTaskRequestSources setAlignMode(String alignMode) {
            this.alignMode = alignMode;
            return this;
        }
        public String getAlignMode() {
            return this.alignMode;
        }

        public CreateMediaConvertTaskRequestSources setAttached(Boolean attached) {
            this.attached = attached;
            return this;
        }
        public Boolean getAttached() {
            return this.attached;
        }

        public CreateMediaConvertTaskRequestSources setDisableAudio(Boolean disableAudio) {
            this.disableAudio = disableAudio;
            return this;
        }
        public Boolean getDisableAudio() {
            return this.disableAudio;
        }

        public CreateMediaConvertTaskRequestSources setDisableVideo(Boolean disableVideo) {
            this.disableVideo = disableVideo;
            return this;
        }
        public Boolean getDisableVideo() {
            return this.disableVideo;
        }

        public CreateMediaConvertTaskRequestSources setDuration(Double duration) {
            this.duration = duration;
            return this;
        }
        public Double getDuration() {
            return this.duration;
        }

        public CreateMediaConvertTaskRequestSources setStartTime(Double startTime) {
            this.startTime = startTime;
            return this;
        }
        public Double getStartTime() {
            return this.startTime;
        }

        public CreateMediaConvertTaskRequestSources setSubtitles(java.util.List<CreateMediaConvertTaskRequestSourcesSubtitles> subtitles) {
            this.subtitles = subtitles;
            return this;
        }
        public java.util.List<CreateMediaConvertTaskRequestSourcesSubtitles> getSubtitles() {
            return this.subtitles;
        }

        public CreateMediaConvertTaskRequestSources setURI(String URI) {
            this.URI = URI;
            return this;
        }
        public String getURI() {
            return this.URI;
        }

    }

    public static class CreateMediaConvertTaskRequestTargetGroupsTargetsSegment extends TeaModel {
        /**
         * <p>The segment duration, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("Duration")
        public Double duration;

        /**
         * <p>The media packaging format. Only hls is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>hls</p>
         */
        @NameInMap("Format")
        public String format;

        /**
         * <p>The start number of segments. Default value: 0.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("StartNumber")
        public Integer startNumber;

        public static CreateMediaConvertTaskRequestTargetGroupsTargetsSegment build(java.util.Map<String, ?> map) throws Exception {
            CreateMediaConvertTaskRequestTargetGroupsTargetsSegment self = new CreateMediaConvertTaskRequestTargetGroupsTargetsSegment();
            return TeaModel.build(map, self);
        }

        public CreateMediaConvertTaskRequestTargetGroupsTargetsSegment setDuration(Double duration) {
            this.duration = duration;
            return this;
        }
        public Double getDuration() {
            return this.duration;
        }

        public CreateMediaConvertTaskRequestTargetGroupsTargetsSegment setFormat(String format) {
            this.format = format;
            return this;
        }
        public String getFormat() {
            return this.format;
        }

        public CreateMediaConvertTaskRequestTargetGroupsTargetsSegment setStartNumber(Integer startNumber) {
            this.startNumber = startNumber;
            return this;
        }
        public Integer getStartNumber() {
            return this.startNumber;
        }

    }

    public static class CreateMediaConvertTaskRequestTargetGroupsTargets extends TeaModel {
        /**
         * <p>The audio processing parameter settings.</p>
         * <blockquote>
         * <p>Notice: If Audio is empty, the first audio stream (if any) is directly copied to the output file.
         * </notice></p>
         * </blockquote>
         */
        @NameInMap("Audio")
        public TargetAudio audio;

        /**
         * <p>The packaging container type. Only mp4 and ts are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>mp4</p>
         */
        @NameInMap("Container")
        public String container;

        /**
         * <p>The media packaging configurations.</p>
         */
        @NameInMap("Segment")
        public CreateMediaConvertTaskRequestTargetGroupsTargetsSegment segment;

        /**
         * <p>The media playback speed setting. Valid values: [0.5, 1.0]. Default value: 1.0.</p>
         * <blockquote>
         * <p>The ratio of the default playback speed of the transcoded media file to that of the source media file. This is not speed-adjusted transcoding.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("Speed")
        public Float speed;

        /**
         * <p>Specifies whether to remove metadata. Default value: false.</p>
         */
        @NameInMap("StripMetadata")
        public Boolean stripMetadata;

        /**
         * <p>The subtitle processing parameter settings. </p>
         * <blockquote>
         * <p>Notice: You must use the Subtitle.ExtractSubtitle parameter to package subtitle streams. The Subtitle.ExtractSubtitle.URI must be in the same directory as TargetGroups.URI or in its subdirectory. Subtitle.ExtractSubtitle.Format must be set to vtt. You only need to configure this in one Target to package all subtitle streams.</p>
         * </blockquote>
         */
        @NameInMap("Subtitle")
        public TargetSubtitle subtitle;

        /**
         * <p>The OSS address of the HLS Media Playlist file output by the packaging subtask.</p>
         * <blockquote>
         * <p>Notice: This URI must be in the same directory as or a subdirectory of TargetGroups.URI.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>oss://test-bucket/test-target-object.mp4</p>
         */
        @NameInMap("URI")
        public String URI;

        /**
         * <p>The video processing parameter settings.</p>
         * <blockquote>
         * <p>Notice: If Video is empty, the first video stream (if any) is directly copied to the output file.
         * </notice></p>
         * </blockquote>
         */
        @NameInMap("Video")
        public TargetVideo video;

        public static CreateMediaConvertTaskRequestTargetGroupsTargets build(java.util.Map<String, ?> map) throws Exception {
            CreateMediaConvertTaskRequestTargetGroupsTargets self = new CreateMediaConvertTaskRequestTargetGroupsTargets();
            return TeaModel.build(map, self);
        }

        public CreateMediaConvertTaskRequestTargetGroupsTargets setAudio(TargetAudio audio) {
            this.audio = audio;
            return this;
        }
        public TargetAudio getAudio() {
            return this.audio;
        }

        public CreateMediaConvertTaskRequestTargetGroupsTargets setContainer(String container) {
            this.container = container;
            return this;
        }
        public String getContainer() {
            return this.container;
        }

        public CreateMediaConvertTaskRequestTargetGroupsTargets setSegment(CreateMediaConvertTaskRequestTargetGroupsTargetsSegment segment) {
            this.segment = segment;
            return this;
        }
        public CreateMediaConvertTaskRequestTargetGroupsTargetsSegment getSegment() {
            return this.segment;
        }

        public CreateMediaConvertTaskRequestTargetGroupsTargets setSpeed(Float speed) {
            this.speed = speed;
            return this;
        }
        public Float getSpeed() {
            return this.speed;
        }

        public CreateMediaConvertTaskRequestTargetGroupsTargets setStripMetadata(Boolean stripMetadata) {
            this.stripMetadata = stripMetadata;
            return this;
        }
        public Boolean getStripMetadata() {
            return this.stripMetadata;
        }

        public CreateMediaConvertTaskRequestTargetGroupsTargets setSubtitle(TargetSubtitle subtitle) {
            this.subtitle = subtitle;
            return this;
        }
        public TargetSubtitle getSubtitle() {
            return this.subtitle;
        }

        public CreateMediaConvertTaskRequestTargetGroupsTargets setURI(String URI) {
            this.URI = URI;
            return this;
        }
        public String getURI() {
            return this.URI;
        }

        public CreateMediaConvertTaskRequestTargetGroupsTargets setVideo(TargetVideo video) {
            this.video = video;
            return this;
        }
        public TargetVideo getVideo() {
            return this.video;
        }

    }

    public static class CreateMediaConvertTaskRequestTargetGroups extends TeaModel {
        /**
         * <p>The list of media packaging subtasks. Each Target corresponds to a variant stream (#EXT-X-STREAM-INF) in the HLS Master Playlist and generates the corresponding HLS Media Playlist.</p>
         */
        @NameInMap("Targets")
        public java.util.List<CreateMediaConvertTaskRequestTargetGroupsTargets> targets;

        /**
         * <p>The OSS address of the HLS Master Playlist file output by the packaging task.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://test-bucket/test-object/master.m3u8</p>
         */
        @NameInMap("URI")
        public String URI;

        public static CreateMediaConvertTaskRequestTargetGroups build(java.util.Map<String, ?> map) throws Exception {
            CreateMediaConvertTaskRequestTargetGroups self = new CreateMediaConvertTaskRequestTargetGroups();
            return TeaModel.build(map, self);
        }

        public CreateMediaConvertTaskRequestTargetGroups setTargets(java.util.List<CreateMediaConvertTaskRequestTargetGroupsTargets> targets) {
            this.targets = targets;
            return this;
        }
        public java.util.List<CreateMediaConvertTaskRequestTargetGroupsTargets> getTargets() {
            return this.targets;
        }

        public CreateMediaConvertTaskRequestTargetGroups setURI(String URI) {
            this.URI = URI;
            return this;
        }
        public String getURI() {
            return this.URI;
        }

    }

    public static class CreateMediaConvertTaskRequestTargetsAttachedPicture extends TeaModel {
        /**
         * <p>The list of index numbers of the source file cover images to be processed. A null value (default) indicates that no cover images are retained. An index number of -1 indicates that all cover images are retained. </p>
         * <ul>
         * <li>Example: [0,1] processes the cover images with index numbers 0 and 1; [1] processes the cover image with index number 1; [-1] processes all cover images.</li>
         * </ul>
         * <blockquote>
         * <p>Only cover images with existing index numbers are processed. If the cover image corresponding to an index number does not exist, the index number is ignored.</p>
         * </blockquote>
         */
        @NameInMap("Stream")
        public java.util.List<Integer> stream;

        public static CreateMediaConvertTaskRequestTargetsAttachedPicture build(java.util.Map<String, ?> map) throws Exception {
            CreateMediaConvertTaskRequestTargetsAttachedPicture self = new CreateMediaConvertTaskRequestTargetsAttachedPicture();
            return TeaModel.build(map, self);
        }

        public CreateMediaConvertTaskRequestTargetsAttachedPicture setStream(java.util.List<Integer> stream) {
            this.stream = stream;
            return this;
        }
        public java.util.List<Integer> getStream() {
            return this.stream;
        }

    }

    public static class CreateMediaConvertTaskRequestTargetsData extends TeaModel {
        /**
         * <p>The list of index numbers of the source file data streams to be processed. A null value (default) indicates that no data streams are retained. An index number of -1 indicates that all data streams are retained.</p>
         * <ul>
         * <li>Example: [0,1] processes the data streams with index numbers 0 and 1; [1] processes the data stream with index number 1; [-1] processes all data streams.</li>
         * </ul>
         * <blockquote>
         * <p>Only data streams with existing index numbers are processed. If the data stream corresponding to an index number does not exist, the index number is ignored.</p>
         * </blockquote>
         */
        @NameInMap("Stream")
        public java.util.List<Integer> stream;

        public static CreateMediaConvertTaskRequestTargetsData build(java.util.Map<String, ?> map) throws Exception {
            CreateMediaConvertTaskRequestTargetsData self = new CreateMediaConvertTaskRequestTargetsData();
            return TeaModel.build(map, self);
        }

        public CreateMediaConvertTaskRequestTargetsData setStream(java.util.List<Integer> stream) {
            this.stream = stream;
            return this;
        }
        public java.util.List<Integer> getStream() {
            return this.stream;
        }

    }

    public static class CreateMediaConvertTaskRequestTargetsSegment extends TeaModel {
        /**
         * <p>The segment length, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("Duration")
        public Double duration;

        /**
         * <p>The media segmentation format. Valid values:</p>
         * <ul>
         * <li>hls</li>
         * <li>dash</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>hls</p>
         */
        @NameInMap("Format")
        public String format;

        /**
         * <p>The start number. This parameter is supported only for hls. Default value: 0.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("StartNumber")
        public Integer startNumber;

        public static CreateMediaConvertTaskRequestTargetsSegment build(java.util.Map<String, ?> map) throws Exception {
            CreateMediaConvertTaskRequestTargetsSegment self = new CreateMediaConvertTaskRequestTargetsSegment();
            return TeaModel.build(map, self);
        }

        public CreateMediaConvertTaskRequestTargetsSegment setDuration(Double duration) {
            this.duration = duration;
            return this;
        }
        public Double getDuration() {
            return this.duration;
        }

        public CreateMediaConvertTaskRequestTargetsSegment setFormat(String format) {
            this.format = format;
            return this;
        }
        public String getFormat() {
            return this.format;
        }

        public CreateMediaConvertTaskRequestTargetsSegment setStartNumber(Integer startNumber) {
            this.startNumber = startNumber;
            return this;
        }
        public Integer getStartNumber() {
            return this.startNumber;
        }

    }

    public static class CreateMediaConvertTaskRequestTargets extends TeaModel {
        /**
         * <p>The cover image retention configurations. By default, cover images are not retained.</p>
         * <blockquote>
         * <p>Notice: Cover images can be retained only when Container is set to mp4 or mkv.</p>
         * </blockquote>
         */
        @NameInMap("AttachedPicture")
        public CreateMediaConvertTaskRequestTargetsAttachedPicture attachedPicture;

        /**
         * <p>The audio processing parameter settings.</p>
         * <blockquote>
         * <p>Notice: If Audio is empty, the first audio stream (if any) is directly copied to the output file.
         * </notice></p>
         * </blockquote>
         */
        @NameInMap("Audio")
        public TargetAudio audio;

        /**
         * <p>The media container type. Valid values:</p>
         * <ul>
         * <li>Audio and video containers: mp4, mkv, mov, asf, avi, mxf, ts, and flv.</li>
         * <li>Audio containers: mp3, aac, flac, oga, ac3, and opus.<blockquote>
         * <p>Notice: The Container and URI parameters must be set at the same time. If you only extract subtitles, extract frames, generate sprite images, or convert media to animated images, you must set both Container and URI to null. In this case, parameters such as Segment, Video, Audio, and Speed are invalid.
         * </notice></p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>mp4</p>
         */
        @NameInMap("Container")
        public String container;

        /**
         * <p>The data stream retention configurations. By default, data streams are not retained.</p>
         * <blockquote>
         * <p>Notice: Data streams can be retained only when Container is set to mp4.</p>
         * </blockquote>
         */
        @NameInMap("Data")
        public CreateMediaConvertTaskRequestTargetsData data;

        /**
         * <p>The parameter settings for frame capture, sprite snapshot capture, and animated image generation.</p>
         */
        @NameInMap("Image")
        public TargetImage image;

        /**
         * <p>The media segmentation settings. By default, segmentation is not performed.</p>
         */
        @NameInMap("Segment")
        public CreateMediaConvertTaskRequestTargetsSegment segment;

        /**
         * <p>The media playback speed setting. Valid values: [0.5, 1.0]. Default value: 1.0.</p>
         * <blockquote>
         * <p>The ratio of the default playback speed of the transcoded media file to that of the source media file. This is not speed-adjusted transcoding.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("Speed")
        public Float speed;

        /**
         * <p>Specifies whether to remove metadata such as <code>title</code> and <code>album</code> from the media file. Default value: false.</p>
         */
        @NameInMap("StripMetadata")
        public Boolean stripMetadata;

        /**
         * <p>The subtitle processing parameter settings.</p>
         * <blockquote>
         * <p>Notice: If Subtitle is empty, the first subtitle stream (if any) is directly copied to the output file.
         * </notice></p>
         * </blockquote>
         */
        @NameInMap("Subtitle")
        public TargetSubtitle subtitle;

        /**
         * <p>The OSS URL of the media transcoding output file.</p>
         * <p>The OSS URL format is <code>oss://${Bucket}/${Object}</code>, where <code>${Bucket}</code> is the name of the OSS bucket in the same region as the current project, and <code>${Object}</code> is the full path of the file including the file extension.</p>
         * <ul>
         * <li>If <strong>URI</strong> has file name extension, the OSS URL of the transcoded media file is the same as <strong>URI</strong>. If multiple output files are generated, they may overwrite each other.</li>
         * <li>If <strong>URI</strong> does not have file name extension, the OSS URL of the transcoded media file is determined by the <strong>URI</strong>, <strong>Container</strong>, and <strong>Segment</strong> parameters. For example, if <strong>URI</strong> is <code>oss://examplebucket/outputVideo</code>:<ul>
         * <li>If <strong>Container</strong> is <code>mp4</code> and <strong>Segment</strong> is empty, the OSS URL of the generated media file is <code>oss://examplebucket/outputVideo.mp4</code>.</li>
         * <li>If <strong>Container</strong> is <code>ts</code> and <strong>Format</strong> in <strong>Segment</strong> is <code>hls</code>, an m3u8 file with the OSS URL <code>oss://examplebucket/outputVideo.m3u8</code> and multiple ts files with the <code>oss://examplebucket/outputVideo</code> prefix are generated.</li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>oss://test-bucket/test-target-object.mp4</p>
         */
        @NameInMap("URI")
        public String URI;

        /**
         * <p>The video processing parameter settings.</p>
         * <blockquote>
         * <p>Notice: If Video is empty, the first video stream (if any) is directly copied to the output file.
         * </notice></p>
         * </blockquote>
         */
        @NameInMap("Video")
        public TargetVideo video;

        public static CreateMediaConvertTaskRequestTargets build(java.util.Map<String, ?> map) throws Exception {
            CreateMediaConvertTaskRequestTargets self = new CreateMediaConvertTaskRequestTargets();
            return TeaModel.build(map, self);
        }

        public CreateMediaConvertTaskRequestTargets setAttachedPicture(CreateMediaConvertTaskRequestTargetsAttachedPicture attachedPicture) {
            this.attachedPicture = attachedPicture;
            return this;
        }
        public CreateMediaConvertTaskRequestTargetsAttachedPicture getAttachedPicture() {
            return this.attachedPicture;
        }

        public CreateMediaConvertTaskRequestTargets setAudio(TargetAudio audio) {
            this.audio = audio;
            return this;
        }
        public TargetAudio getAudio() {
            return this.audio;
        }

        public CreateMediaConvertTaskRequestTargets setContainer(String container) {
            this.container = container;
            return this;
        }
        public String getContainer() {
            return this.container;
        }

        public CreateMediaConvertTaskRequestTargets setData(CreateMediaConvertTaskRequestTargetsData data) {
            this.data = data;
            return this;
        }
        public CreateMediaConvertTaskRequestTargetsData getData() {
            return this.data;
        }

        public CreateMediaConvertTaskRequestTargets setImage(TargetImage image) {
            this.image = image;
            return this;
        }
        public TargetImage getImage() {
            return this.image;
        }

        public CreateMediaConvertTaskRequestTargets setSegment(CreateMediaConvertTaskRequestTargetsSegment segment) {
            this.segment = segment;
            return this;
        }
        public CreateMediaConvertTaskRequestTargetsSegment getSegment() {
            return this.segment;
        }

        public CreateMediaConvertTaskRequestTargets setSpeed(Float speed) {
            this.speed = speed;
            return this;
        }
        public Float getSpeed() {
            return this.speed;
        }

        public CreateMediaConvertTaskRequestTargets setStripMetadata(Boolean stripMetadata) {
            this.stripMetadata = stripMetadata;
            return this;
        }
        public Boolean getStripMetadata() {
            return this.stripMetadata;
        }

        public CreateMediaConvertTaskRequestTargets setSubtitle(TargetSubtitle subtitle) {
            this.subtitle = subtitle;
            return this;
        }
        public TargetSubtitle getSubtitle() {
            return this.subtitle;
        }

        public CreateMediaConvertTaskRequestTargets setURI(String URI) {
            this.URI = URI;
            return this;
        }
        public String getURI() {
            return this.URI;
        }

        public CreateMediaConvertTaskRequestTargets setVideo(TargetVideo video) {
            this.video = video;
            return this;
        }
        public TargetVideo getVideo() {
            return this.video;
        }

    }

}
