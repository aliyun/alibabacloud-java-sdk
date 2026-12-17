// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class AddTemplateResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>FA258E67-09B8-4EAA-8F33-BA567834A2C3</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The details of the transcoding template.</p>
     */
    @NameInMap("Template")
    public AddTemplateResponseBodyTemplate template;

    public static AddTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AddTemplateResponseBody self = new AddTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    public AddTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public AddTemplateResponseBody setTemplate(AddTemplateResponseBodyTemplate template) {
        this.template = template;
        return this;
    }
    public AddTemplateResponseBodyTemplate getTemplate() {
        return this.template;
    }

    public static class AddTemplateResponseBodyTemplateAudioVolume extends TeaModel {
        /**
         * <p>The target volume. This parameter takes effect only when Method is set to dynamic. Unit: dB. Valid values: [-70, -5]. Default value: -6.</p>
         * 
         * <strong>example:</strong>
         * <p>-6</p>
         */
        @NameInMap("IntegratedLoudnessTarget")
        public String integratedLoudnessTarget;

        /**
         * <p>The volume adjustment level.</p>
         * <ul>
         * <li><p>Default value: <strong>-20</strong>.</p>
         * </li>
         * <li><p>Unit: dB.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>-20</p>
         */
        @NameInMap("Level")
        public String level;

        /**
         * <p>The fluctuation range relative to the target volume. This parameter takes effect only when Method is set to dynamic. Unit: dB. Valid values: [1, 20]. Default value: 8.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("LoudnessRangeTarget")
        public String loudnessRangeTarget;

        /**
         * <p>The volume adjustment method. Valid values:</p>
         * <ul>
         * <li><strong>auto</strong>: automatic adjustment</li>
         * <li><strong>dynamic</strong>: dynamic adjustment</li>
         * <li><strong>linear</strong>: linear adjustment</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>auto</p>
         */
        @NameInMap("Method")
        public String method;

        /**
         * <p>The volume adjustment coefficient. This parameter takes effect only when Method is set to adaptive. Valid values: [0, 1]. Default value: 0.9.</p>
         * 
         * <strong>example:</strong>
         * <p>0.9</p>
         */
        @NameInMap("PeakLevel")
        public String peakLevel;

        /**
         * <p>The Peak Volume. This parameter takes effect only when Method is set to dynamic. Unit: dB. Valid values: [-9, 0]. Default value: -1.</p>
         * 
         * <strong>example:</strong>
         * <p>-1</p>
         */
        @NameInMap("TruePeak")
        public String truePeak;

        public static AddTemplateResponseBodyTemplateAudioVolume build(java.util.Map<String, ?> map) throws Exception {
            AddTemplateResponseBodyTemplateAudioVolume self = new AddTemplateResponseBodyTemplateAudioVolume();
            return TeaModel.build(map, self);
        }

        public AddTemplateResponseBodyTemplateAudioVolume setIntegratedLoudnessTarget(String integratedLoudnessTarget) {
            this.integratedLoudnessTarget = integratedLoudnessTarget;
            return this;
        }
        public String getIntegratedLoudnessTarget() {
            return this.integratedLoudnessTarget;
        }

        public AddTemplateResponseBodyTemplateAudioVolume setLevel(String level) {
            this.level = level;
            return this;
        }
        public String getLevel() {
            return this.level;
        }

        public AddTemplateResponseBodyTemplateAudioVolume setLoudnessRangeTarget(String loudnessRangeTarget) {
            this.loudnessRangeTarget = loudnessRangeTarget;
            return this;
        }
        public String getLoudnessRangeTarget() {
            return this.loudnessRangeTarget;
        }

        public AddTemplateResponseBodyTemplateAudioVolume setMethod(String method) {
            this.method = method;
            return this;
        }
        public String getMethod() {
            return this.method;
        }

        public AddTemplateResponseBodyTemplateAudioVolume setPeakLevel(String peakLevel) {
            this.peakLevel = peakLevel;
            return this;
        }
        public String getPeakLevel() {
            return this.peakLevel;
        }

        public AddTemplateResponseBodyTemplateAudioVolume setTruePeak(String truePeak) {
            this.truePeak = truePeak;
            return this;
        }
        public String getTruePeak() {
            return this.truePeak;
        }

    }

    public static class AddTemplateResponseBodyTemplateAudio extends TeaModel {
        /**
         * <p>The audio bitrate of the output file.</p>
         * <ul>
         * <li>Unit: Kbps.</li>
         * <li>Default value: <strong>128</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        @NameInMap("Bitrate")
        public String bitrate;

        /**
         * <p>The number of audio channels. Default value: <strong>2</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Channels")
        public String channels;

        /**
         * <p>The audio codec format. Default value: <strong>aac</strong>. Valid values:</p>
         * <ul>
         * <li><p><strong>aac</strong></p>
         * </li>
         * <li><p><strong>mp3</strong></p>
         * </li>
         * <li><p><strong>vorbis</strong></p>
         * </li>
         * <li><p><strong>flac</strong></p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>aac</p>
         */
        @NameInMap("Codec")
        public String codec;

        /**
         * <p>The audio encoding profile. When <strong>Codec</strong> is set to <strong>aac</strong>, valid values are:</p>
         * <ul>
         * <li><p><strong>aac_low</strong></p>
         * </li>
         * <li><p><strong>aac_he</strong></p>
         * </li>
         * <li><p><strong>aac_he_v2</strong></p>
         * </li>
         * <li><p><strong>aac_ld</strong></p>
         * </li>
         * <li><p><strong>aac_eld</strong></p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>aac_low</p>
         */
        @NameInMap("Profile")
        public String profile;

        /**
         * <p>The strength of the independent denoising algorithm.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Qscale")
        public String qscale;

        /**
         * <p>Specifies whether to remove the audio stream.</p>
         * <ul>
         * <li><p><strong>true</strong>: removes the audio stream.</p>
         * </li>
         * <li><p><strong>false</strong>: retains the audio stream.</p>
         * </li>
         * <li><p>Default value: <strong>false</strong>.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Remove")
        public String remove;

        /**
         * <p>The sampling rate.</p>
         * <ul>
         * <li>Unit: Hz.</li>
         * <li>Default value: <strong>44100</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>44100</p>
         */
        @NameInMap("Samplerate")
        public String samplerate;

        /**
         * <p>The volume details.</p>
         */
        @NameInMap("Volume")
        public AddTemplateResponseBodyTemplateAudioVolume volume;

        public static AddTemplateResponseBodyTemplateAudio build(java.util.Map<String, ?> map) throws Exception {
            AddTemplateResponseBodyTemplateAudio self = new AddTemplateResponseBodyTemplateAudio();
            return TeaModel.build(map, self);
        }

        public AddTemplateResponseBodyTemplateAudio setBitrate(String bitrate) {
            this.bitrate = bitrate;
            return this;
        }
        public String getBitrate() {
            return this.bitrate;
        }

        public AddTemplateResponseBodyTemplateAudio setChannels(String channels) {
            this.channels = channels;
            return this;
        }
        public String getChannels() {
            return this.channels;
        }

        public AddTemplateResponseBodyTemplateAudio setCodec(String codec) {
            this.codec = codec;
            return this;
        }
        public String getCodec() {
            return this.codec;
        }

        public AddTemplateResponseBodyTemplateAudio setProfile(String profile) {
            this.profile = profile;
            return this;
        }
        public String getProfile() {
            return this.profile;
        }

        public AddTemplateResponseBodyTemplateAudio setQscale(String qscale) {
            this.qscale = qscale;
            return this;
        }
        public String getQscale() {
            return this.qscale;
        }

        public AddTemplateResponseBodyTemplateAudio setRemove(String remove) {
            this.remove = remove;
            return this;
        }
        public String getRemove() {
            return this.remove;
        }

        public AddTemplateResponseBodyTemplateAudio setSamplerate(String samplerate) {
            this.samplerate = samplerate;
            return this;
        }
        public String getSamplerate() {
            return this.samplerate;
        }

        public AddTemplateResponseBodyTemplateAudio setVolume(AddTemplateResponseBodyTemplateAudioVolume volume) {
            this.volume = volume;
            return this;
        }
        public AddTemplateResponseBodyTemplateAudioVolume getVolume() {
            return this.volume;
        }

    }

    public static class AddTemplateResponseBodyTemplateContainer extends TeaModel {
        /**
         * <p>The container format.</p>
         * 
         * <strong>example:</strong>
         * <p>mp4</p>
         */
        @NameInMap("Format")
        public String format;

        public static AddTemplateResponseBodyTemplateContainer build(java.util.Map<String, ?> map) throws Exception {
            AddTemplateResponseBodyTemplateContainer self = new AddTemplateResponseBodyTemplateContainer();
            return TeaModel.build(map, self);
        }

        public AddTemplateResponseBodyTemplateContainer setFormat(String format) {
            this.format = format;
            return this;
        }
        public String getFormat() {
            return this.format;
        }

    }

    public static class AddTemplateResponseBodyTemplateMuxConfigGif extends TeaModel {
        /**
         * <p>The color dithering method for the palette. Valid values: sierra and bayer.</p>
         * 
         * <strong>example:</strong>
         * <p>sierra</p>
         */
        @NameInMap("DitherMode")
        public String ditherMode;

        /**
         * <p>The pause duration of the last frame. Unit: centiseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("FinalDelay")
        public String finalDelay;

        /**
         * <p>Specifies whether to use a custom palette.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsCustomPalette")
        public String isCustomPalette;

        /**
         * <p>The number of loops.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Loop")
        public String loop;

        public static AddTemplateResponseBodyTemplateMuxConfigGif build(java.util.Map<String, ?> map) throws Exception {
            AddTemplateResponseBodyTemplateMuxConfigGif self = new AddTemplateResponseBodyTemplateMuxConfigGif();
            return TeaModel.build(map, self);
        }

        public AddTemplateResponseBodyTemplateMuxConfigGif setDitherMode(String ditherMode) {
            this.ditherMode = ditherMode;
            return this;
        }
        public String getDitherMode() {
            return this.ditherMode;
        }

        public AddTemplateResponseBodyTemplateMuxConfigGif setFinalDelay(String finalDelay) {
            this.finalDelay = finalDelay;
            return this;
        }
        public String getFinalDelay() {
            return this.finalDelay;
        }

        public AddTemplateResponseBodyTemplateMuxConfigGif setIsCustomPalette(String isCustomPalette) {
            this.isCustomPalette = isCustomPalette;
            return this;
        }
        public String getIsCustomPalette() {
            return this.isCustomPalette;
        }

        public AddTemplateResponseBodyTemplateMuxConfigGif setLoop(String loop) {
            this.loop = loop;
            return this;
        }
        public String getLoop() {
            return this.loop;
        }

    }

    public static class AddTemplateResponseBodyTemplateMuxConfigSegment extends TeaModel {
        /**
         * <p>The segment duration. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Duration")
        public String duration;

        public static AddTemplateResponseBodyTemplateMuxConfigSegment build(java.util.Map<String, ?> map) throws Exception {
            AddTemplateResponseBodyTemplateMuxConfigSegment self = new AddTemplateResponseBodyTemplateMuxConfigSegment();
            return TeaModel.build(map, self);
        }

        public AddTemplateResponseBodyTemplateMuxConfigSegment setDuration(String duration) {
            this.duration = duration;
            return this;
        }
        public String getDuration() {
            return this.duration;
        }

    }

    public static class AddTemplateResponseBodyTemplateMuxConfigWebp extends TeaModel {
        /**
         * <p>The number of loops.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Loop")
        public String loop;

        public static AddTemplateResponseBodyTemplateMuxConfigWebp build(java.util.Map<String, ?> map) throws Exception {
            AddTemplateResponseBodyTemplateMuxConfigWebp self = new AddTemplateResponseBodyTemplateMuxConfigWebp();
            return TeaModel.build(map, self);
        }

        public AddTemplateResponseBodyTemplateMuxConfigWebp setLoop(String loop) {
            this.loop = loop;
            return this;
        }
        public String getLoop() {
            return this.loop;
        }

    }

    public static class AddTemplateResponseBodyTemplateMuxConfig extends TeaModel {
        /**
         * <p>The muxing configuration for GIF.</p>
         */
        @NameInMap("Gif")
        public AddTemplateResponseBodyTemplateMuxConfigGif gif;

        /**
         * <p>The segment configuration.</p>
         */
        @NameInMap("Segment")
        public AddTemplateResponseBodyTemplateMuxConfigSegment segment;

        /**
         * <p>The muxing configuration for WebP.</p>
         */
        @NameInMap("Webp")
        public AddTemplateResponseBodyTemplateMuxConfigWebp webp;

        public static AddTemplateResponseBodyTemplateMuxConfig build(java.util.Map<String, ?> map) throws Exception {
            AddTemplateResponseBodyTemplateMuxConfig self = new AddTemplateResponseBodyTemplateMuxConfig();
            return TeaModel.build(map, self);
        }

        public AddTemplateResponseBodyTemplateMuxConfig setGif(AddTemplateResponseBodyTemplateMuxConfigGif gif) {
            this.gif = gif;
            return this;
        }
        public AddTemplateResponseBodyTemplateMuxConfigGif getGif() {
            return this.gif;
        }

        public AddTemplateResponseBodyTemplateMuxConfig setSegment(AddTemplateResponseBodyTemplateMuxConfigSegment segment) {
            this.segment = segment;
            return this;
        }
        public AddTemplateResponseBodyTemplateMuxConfigSegment getSegment() {
            return this.segment;
        }

        public AddTemplateResponseBodyTemplateMuxConfig setWebp(AddTemplateResponseBodyTemplateMuxConfigWebp webp) {
            this.webp = webp;
            return this;
        }
        public AddTemplateResponseBodyTemplateMuxConfigWebp getWebp() {
            return this.webp;
        }

    }

    public static class AddTemplateResponseBodyTemplateTransConfig extends TeaModel {
        /**
         * <p>The resolution adjustment method. Default value: <strong>none</strong>. Valid values:</p>
         * <ul>
         * <li><p><strong>rescale</strong>: stretches the video to fit the resolution.</p>
         * </li>
         * <li><p><strong>crop</strong>: crops the video in batches.</p>
         * </li>
         * <li><p><strong>none</strong>: makes no changes.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>rescale</p>
         */
        @NameInMap("AdjDarMethod")
        public String adjDarMethod;

        /**
         * <p>Specifies whether to check the audio bitrate. If the output audio bitrate is greater than the source audio bitrate, the output audio bitrate is considered equal to the source audio bitrate, and the specified audio bitrate parameter does not take effect. The priority of this parameter is lower than that of IsCheckAudioBitrateFail.</p>
         * <ul>
         * <li><strong>true</strong>: checks the audio bitrate.</li>
         * <li><strong>false</strong>: does not check the audio bitrate.</li>
         * <li>Default value:<ul>
         * <li>false if the parameter is empty and the codec is different from that of the input source.</li>
         * <li>true if the parameter is empty and the codec is the same as that of the input source.</li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsCheckAudioBitrate")
        public String isCheckAudioBitrate;

        /**
         * <p>Specifies whether to check the audio bitrate. If the output audio bitrate is greater than the source audio bitrate, the priority of this parameter is higher than that of <strong>IsCheckAudioBitrate</strong>.</p>
         * <ul>
         * <li><p><strong>true</strong>: skips transcoding.</p>
         * </li>
         * <li><p><strong>false</strong>: does not check the audio bitrate.</p>
         * </li>
         * <li><p>Default value: <strong>false</strong>.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsCheckAudioBitrateFail")
        public String isCheckAudioBitrateFail;

        /**
         * <p>Specifies whether to check the resolution. If the output resolution is greater than the input resolution in width or height, the output resolution is set to the input resolution.</p>
         * <ul>
         * <li><strong>true</strong>: checks the resolution.</li>
         * <li><strong>false</strong>: does not check the resolution.</li>
         * <li>Default value: <strong>false</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsCheckReso")
        public String isCheckReso;

        /**
         * <p>Specifies whether to check the resolution. If the output resolution is greater than the input resolution in width or height, a transcoding failure is returned.</p>
         * <ul>
         * <li><p><strong>true</strong>: checks the resolution.</p>
         * </li>
         * <li><p><strong>false</strong>: does not check the resolution.</p>
         * </li>
         * <li><p>Default value: <strong>false</strong>.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsCheckResoFail")
        public String isCheckResoFail;

        /**
         * <p>Specifies whether to check the video bitrate. If the output video bitrate is greater than the input video bitrate, the output video bitrate is set to the input video bitrate.</p>
         * <ul>
         * <li><p><strong>true</strong>: checks the video bitrate.</p>
         * </li>
         * <li><p><strong>false</strong>: does not check the video bitrate.</p>
         * </li>
         * <li><p>Default value: <strong>false</strong>.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsCheckVideoBitrate")
        public String isCheckVideoBitrate;

        /**
         * <p>Specifies whether to check the video bitrate. If the output video bitrate is greater than the source video bitrate, the priority of this parameter is higher than that of IsCheckVideoBitrate.</p>
         * <ul>
         * <li><p><strong>true</strong>: skips transcoding.</p>
         * </li>
         * <li><p><strong>false</strong>: does not check the video bitrate.</p>
         * </li>
         * <li><p>Default value: <strong>false</strong>.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsCheckVideoBitrateFail")
        public String isCheckVideoBitrateFail;

        /**
         * <p>The transcoding mode. Valid values:</p>
         * <ul>
         * <li><p><strong>onepass</strong></p>
         * </li>
         * <li><p><strong>twopass</strong></p>
         * </li>
         * <li><p><strong>CBR</strong></p>
         * </li>
         * <li><p>Default value: <strong>onepass</strong></p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>onepass</p>
         */
        @NameInMap("TransMode")
        public String transMode;

        public static AddTemplateResponseBodyTemplateTransConfig build(java.util.Map<String, ?> map) throws Exception {
            AddTemplateResponseBodyTemplateTransConfig self = new AddTemplateResponseBodyTemplateTransConfig();
            return TeaModel.build(map, self);
        }

        public AddTemplateResponseBodyTemplateTransConfig setAdjDarMethod(String adjDarMethod) {
            this.adjDarMethod = adjDarMethod;
            return this;
        }
        public String getAdjDarMethod() {
            return this.adjDarMethod;
        }

        public AddTemplateResponseBodyTemplateTransConfig setIsCheckAudioBitrate(String isCheckAudioBitrate) {
            this.isCheckAudioBitrate = isCheckAudioBitrate;
            return this;
        }
        public String getIsCheckAudioBitrate() {
            return this.isCheckAudioBitrate;
        }

        public AddTemplateResponseBodyTemplateTransConfig setIsCheckAudioBitrateFail(String isCheckAudioBitrateFail) {
            this.isCheckAudioBitrateFail = isCheckAudioBitrateFail;
            return this;
        }
        public String getIsCheckAudioBitrateFail() {
            return this.isCheckAudioBitrateFail;
        }

        public AddTemplateResponseBodyTemplateTransConfig setIsCheckReso(String isCheckReso) {
            this.isCheckReso = isCheckReso;
            return this;
        }
        public String getIsCheckReso() {
            return this.isCheckReso;
        }

        public AddTemplateResponseBodyTemplateTransConfig setIsCheckResoFail(String isCheckResoFail) {
            this.isCheckResoFail = isCheckResoFail;
            return this;
        }
        public String getIsCheckResoFail() {
            return this.isCheckResoFail;
        }

        public AddTemplateResponseBodyTemplateTransConfig setIsCheckVideoBitrate(String isCheckVideoBitrate) {
            this.isCheckVideoBitrate = isCheckVideoBitrate;
            return this;
        }
        public String getIsCheckVideoBitrate() {
            return this.isCheckVideoBitrate;
        }

        public AddTemplateResponseBodyTemplateTransConfig setIsCheckVideoBitrateFail(String isCheckVideoBitrateFail) {
            this.isCheckVideoBitrateFail = isCheckVideoBitrateFail;
            return this;
        }
        public String getIsCheckVideoBitrateFail() {
            return this.isCheckVideoBitrateFail;
        }

        public AddTemplateResponseBodyTemplateTransConfig setTransMode(String transMode) {
            this.transMode = transMode;
            return this;
        }
        public String getTransMode() {
            return this.transMode;
        }

    }

    public static class AddTemplateResponseBodyTemplateVideoBitrateBnd extends TeaModel {
        /**
         * <p>The maximum bitrate.</p>
         * 
         * <strong>example:</strong>
         * <p>1500</p>
         */
        @NameInMap("Max")
        public String max;

        /**
         * <p>The minimum bitrate.</p>
         * 
         * <strong>example:</strong>
         * <p>800</p>
         */
        @NameInMap("Min")
        public String min;

        public static AddTemplateResponseBodyTemplateVideoBitrateBnd build(java.util.Map<String, ?> map) throws Exception {
            AddTemplateResponseBodyTemplateVideoBitrateBnd self = new AddTemplateResponseBodyTemplateVideoBitrateBnd();
            return TeaModel.build(map, self);
        }

        public AddTemplateResponseBodyTemplateVideoBitrateBnd setMax(String max) {
            this.max = max;
            return this;
        }
        public String getMax() {
            return this.max;
        }

        public AddTemplateResponseBodyTemplateVideoBitrateBnd setMin(String min) {
            this.min = min;
            return this;
        }
        public String getMin() {
            return this.min;
        }

    }

    public static class AddTemplateResponseBodyTemplateVideoNarrowBand extends TeaModel {
        /**
         * <p>The upper limit of the dynamic bitrate. After this parameter is set, the average bitrate falls within the range of (0, 1000000].</p>
         * 
         * <strong>example:</strong>
         * <p>3000</p>
         */
        @NameInMap("Abrmax")
        public Float abrmax;

        /**
         * <p>The maximum multiplier for the upper bitrate limit. After this parameter is set, abrmax does not exceed x times the bitrate of the source video. Valid values: (0, 1.0].</p>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("MaxAbrRatio")
        public Float maxAbrRatio;

        /**
         * <p>The Narrowband HD version. Valid value: 1.0.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("Version")
        public String version;

        public static AddTemplateResponseBodyTemplateVideoNarrowBand build(java.util.Map<String, ?> map) throws Exception {
            AddTemplateResponseBodyTemplateVideoNarrowBand self = new AddTemplateResponseBodyTemplateVideoNarrowBand();
            return TeaModel.build(map, self);
        }

        public AddTemplateResponseBodyTemplateVideoNarrowBand setAbrmax(Float abrmax) {
            this.abrmax = abrmax;
            return this;
        }
        public Float getAbrmax() {
            return this.abrmax;
        }

        public AddTemplateResponseBodyTemplateVideoNarrowBand setMaxAbrRatio(Float maxAbrRatio) {
            this.maxAbrRatio = maxAbrRatio;
            return this;
        }
        public Float getMaxAbrRatio() {
            return this.maxAbrRatio;
        }

        public AddTemplateResponseBodyTemplateVideoNarrowBand setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class AddTemplateResponseBodyTemplateVideo extends TeaModel {
        /**
         * <p>The bitrate of the output file. Unit: Kbps.</p>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        @NameInMap("Bitrate")
        public String bitrate;

        /**
         * <p>The video bitrate range.</p>
         */
        @NameInMap("BitrateBnd")
        public AddTemplateResponseBodyTemplateVideoBitrateBnd bitrateBnd;

        /**
         * <p>The buffer size.</p>
         * <ul>
         * <li>Default value: <strong>6000</strong>.</li>
         * <li>Unit: KB.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>6000</p>
         */
        @NameInMap("Bufsize")
        public String bufsize;

        /**
         * <p>The codec format. Valid values: H.264, H.265, GIF, and WEBP. Default value: <strong>H.264</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>H.264</p>
         */
        @NameInMap("Codec")
        public String codec;

        /**
         * <p>The constant rate factor (CRF) for bitrate and quality control. Default value: When the encoding format is H.264, the default value is <strong>23</strong>. When the encoding format is H.265, the default value is <strong>26</strong>.</p>
         * <blockquote>
         * <p>If Crf is set, the Bitrate Settings become invalid.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        @NameInMap("Crf")
        public String crf;

        /**
         * <p>The video cropping configuration. Two methods are supported:</p>
         * <ul>
         * <li><strong>Automatic detection and cropping of black bars</strong>: Set the value to border.</li>
         * <li><strong>Custom cropping</strong>: Specify custom parameters for cropping. Parameter format: width:height:left:top. Example: 1280:800:0:140.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>border</p>
         */
        @NameInMap("Crop")
        public String crop;

        /**
         * <p>The video quality control level.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Degrain")
        public String degrain;

        /**
         * <p>The frame rate. Default value: the frame rate of the input file. If the frame rate of the input file exceeds 60, the value 60 is used. Unit: FPS.</p>
         * 
         * <strong>example:</strong>
         * <p>25</p>
         */
        @NameInMap("Fps")
        public String fps;

        /**
         * <p>The maximum time interval or maximum number of frames between keyframes. When specifying the maximum time interval, the unit must be seconds. When specifying the maximum number of frames, no unit is required. Default value: <strong>10s</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>10s</p>
         */
        @NameInMap("Gop")
        public String gop;

        /**
         * <p>Specifies whether to enable the HDR to SDR conversion feature. When enabled, HDR videos are converted to SDR.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Hdr2sdr")
        public String hdr2sdr;

        /**
         * <p>The video height.</p>
         * <ul>
         * <li>Unit: pixels.</li>
         * <li>Default value: <strong>the original video height</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>800</p>
         */
        @NameInMap("Height")
        public String height;

        /**
         * <p>Specifies whether to enable adaptive landscape and portrait mode (long and short side mode). Default value: <strong>false</strong>. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: enables adaptive landscape and portrait mode.</li>
         * <li><strong>false</strong>: disables adaptive landscape and portrait mode.</li>
         * </ul>
         * <blockquote>
         * <p>The width of the transcoded output corresponds to the long side of the input video (the height for portrait videos), and the height corresponds to the short side of the input video (the width for portrait videos).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("LongShortMode")
        public String longShortMode;

        /**
         * <p>The maximum frame rate.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("MaxFps")
        public String maxFps;

        /**
         * <p>The peak video bitrate. Unit: Kbps.</p>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        @NameInMap("Maxrate")
        public String maxrate;

        /**
         * <p>The Narrowband HD configuration parameters.</p>
         */
        @NameInMap("NarrowBand")
        public AddTemplateResponseBodyTemplateVideoNarrowBand narrowBand;

        /**
         * <p>The video padding configuration. Parameter format: width:height:left:top.</p>
         * 
         * <strong>example:</strong>
         * <p>1280:800:0:140</p>
         */
        @NameInMap("Pad")
        public String pad;

        /**
         * <p>The video pixel format. Valid values include standard pixel formats such as yuv420p and yuvj420p. Default value: <strong>yuv420p</strong> or <strong>the original pixel format</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>yuv420p</p>
         */
        @NameInMap("PixFmt")
        public String pixFmt;

        /**
         * <p>The video algorithm preset. Default value: <strong>medium</strong>. Valid values:</p>
         * <ul>
         * <li><p><strong>veryfast</strong>: ultra-fast</p>
         * </li>
         * <li><p><strong>fast</strong>: fast</p>
         * </li>
         * <li><p><strong>medium</strong>: medium</p>
         * </li>
         * <li><p><strong>slow</strong>: slow</p>
         * </li>
         * <li><p><strong>slower</strong>: ultra-slow</p>
         * </li>
         * </ul>
         * <blockquote>
         * <p>This parameter is supported only by H.264.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>fast</p>
         */
        @NameInMap("Preset")
        public String preset;

        /**
         * <p>The encoding profile.</p>
         * <ul>
         * <li><p><strong>baseline</strong>: suitable for mobile devices.</p>
         * </li>
         * <li><p><strong>main</strong>: suitable for standard-definition devices.</p>
         * </li>
         * <li><p><strong>high</strong>: suitable for high resolution devices.</p>
         * </li>
         * <li><p>Default value: <strong>high</strong>.</p>
         * </li>
         * </ul>
         * <p>Best Practices: If you have multiple resolutions, set the lowest resolution to baseline to ensure playback on low-end devices. Set other resolutions to main or high.</p>
         * <blockquote>
         * <p>This parameter is supported only by H.264.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>high</p>
         */
        @NameInMap("Profile")
        public String profile;

        /**
         * <p>The strength of the independent denoising algorithm.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Qscale")
        public String qscale;

        /**
         * <p>Specifies whether to remove the video stream.</p>
         * <ul>
         * <li><p><strong>true</strong>: removes the video stream.</p>
         * </li>
         * <li><p><strong>false</strong>: retains the video stream.</p>
         * </li>
         * <li><p>Default value: <strong>false</strong>.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Remove")
        public String remove;

        /**
         * <p>The priority of resolution adjustment.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ResoPriority")
        public String resoPriority;

        /**
         * <p>The scan mode. Valid values:</p>
         * <ul>
         * <li><p><strong>interlaced</strong>: interlaced scanning</p>
         * </li>
         * <li><p><strong>progressive</strong>: progressive scanning</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>interlaced</p>
         */
        @NameInMap("ScanMode")
        public String scanMode;

        /**
         * <p>The video width.</p>
         * <ul>
         * <li>Default value: <strong>the original video width</strong>.</li>
         * <li>Unit: pixels.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>256</p>
         */
        @NameInMap("Width")
        public String width;

        public static AddTemplateResponseBodyTemplateVideo build(java.util.Map<String, ?> map) throws Exception {
            AddTemplateResponseBodyTemplateVideo self = new AddTemplateResponseBodyTemplateVideo();
            return TeaModel.build(map, self);
        }

        public AddTemplateResponseBodyTemplateVideo setBitrate(String bitrate) {
            this.bitrate = bitrate;
            return this;
        }
        public String getBitrate() {
            return this.bitrate;
        }

        public AddTemplateResponseBodyTemplateVideo setBitrateBnd(AddTemplateResponseBodyTemplateVideoBitrateBnd bitrateBnd) {
            this.bitrateBnd = bitrateBnd;
            return this;
        }
        public AddTemplateResponseBodyTemplateVideoBitrateBnd getBitrateBnd() {
            return this.bitrateBnd;
        }

        public AddTemplateResponseBodyTemplateVideo setBufsize(String bufsize) {
            this.bufsize = bufsize;
            return this;
        }
        public String getBufsize() {
            return this.bufsize;
        }

        public AddTemplateResponseBodyTemplateVideo setCodec(String codec) {
            this.codec = codec;
            return this;
        }
        public String getCodec() {
            return this.codec;
        }

        public AddTemplateResponseBodyTemplateVideo setCrf(String crf) {
            this.crf = crf;
            return this;
        }
        public String getCrf() {
            return this.crf;
        }

        public AddTemplateResponseBodyTemplateVideo setCrop(String crop) {
            this.crop = crop;
            return this;
        }
        public String getCrop() {
            return this.crop;
        }

        public AddTemplateResponseBodyTemplateVideo setDegrain(String degrain) {
            this.degrain = degrain;
            return this;
        }
        public String getDegrain() {
            return this.degrain;
        }

        public AddTemplateResponseBodyTemplateVideo setFps(String fps) {
            this.fps = fps;
            return this;
        }
        public String getFps() {
            return this.fps;
        }

        public AddTemplateResponseBodyTemplateVideo setGop(String gop) {
            this.gop = gop;
            return this;
        }
        public String getGop() {
            return this.gop;
        }

        public AddTemplateResponseBodyTemplateVideo setHdr2sdr(String hdr2sdr) {
            this.hdr2sdr = hdr2sdr;
            return this;
        }
        public String getHdr2sdr() {
            return this.hdr2sdr;
        }

        public AddTemplateResponseBodyTemplateVideo setHeight(String height) {
            this.height = height;
            return this;
        }
        public String getHeight() {
            return this.height;
        }

        public AddTemplateResponseBodyTemplateVideo setLongShortMode(String longShortMode) {
            this.longShortMode = longShortMode;
            return this;
        }
        public String getLongShortMode() {
            return this.longShortMode;
        }

        public AddTemplateResponseBodyTemplateVideo setMaxFps(String maxFps) {
            this.maxFps = maxFps;
            return this;
        }
        public String getMaxFps() {
            return this.maxFps;
        }

        public AddTemplateResponseBodyTemplateVideo setMaxrate(String maxrate) {
            this.maxrate = maxrate;
            return this;
        }
        public String getMaxrate() {
            return this.maxrate;
        }

        public AddTemplateResponseBodyTemplateVideo setNarrowBand(AddTemplateResponseBodyTemplateVideoNarrowBand narrowBand) {
            this.narrowBand = narrowBand;
            return this;
        }
        public AddTemplateResponseBodyTemplateVideoNarrowBand getNarrowBand() {
            return this.narrowBand;
        }

        public AddTemplateResponseBodyTemplateVideo setPad(String pad) {
            this.pad = pad;
            return this;
        }
        public String getPad() {
            return this.pad;
        }

        public AddTemplateResponseBodyTemplateVideo setPixFmt(String pixFmt) {
            this.pixFmt = pixFmt;
            return this;
        }
        public String getPixFmt() {
            return this.pixFmt;
        }

        public AddTemplateResponseBodyTemplateVideo setPreset(String preset) {
            this.preset = preset;
            return this;
        }
        public String getPreset() {
            return this.preset;
        }

        public AddTemplateResponseBodyTemplateVideo setProfile(String profile) {
            this.profile = profile;
            return this;
        }
        public String getProfile() {
            return this.profile;
        }

        public AddTemplateResponseBodyTemplateVideo setQscale(String qscale) {
            this.qscale = qscale;
            return this;
        }
        public String getQscale() {
            return this.qscale;
        }

        public AddTemplateResponseBodyTemplateVideo setRemove(String remove) {
            this.remove = remove;
            return this;
        }
        public String getRemove() {
            return this.remove;
        }

        public AddTemplateResponseBodyTemplateVideo setResoPriority(String resoPriority) {
            this.resoPriority = resoPriority;
            return this;
        }
        public String getResoPriority() {
            return this.resoPriority;
        }

        public AddTemplateResponseBodyTemplateVideo setScanMode(String scanMode) {
            this.scanMode = scanMode;
            return this;
        }
        public String getScanMode() {
            return this.scanMode;
        }

        public AddTemplateResponseBodyTemplateVideo setWidth(String width) {
            this.width = width;
            return this;
        }
        public String getWidth() {
            return this.width;
        }

    }

    public static class AddTemplateResponseBodyTemplate extends TeaModel {
        /**
         * <p>The audio codec configuration.</p>
         */
        @NameInMap("Audio")
        public AddTemplateResponseBodyTemplateAudio audio;

        /**
         * <p>The container.</p>
         */
        @NameInMap("Container")
        public AddTemplateResponseBodyTemplateContainer container;

        /**
         * <p>The ID of the transcoding template. Save this ID for subsequent calls to other related API operations.</p>
         * 
         * <strong>example:</strong>
         * <p>16f01ad6175e4230ac42bb5182cd****</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The transcoding muxing configuration.</p>
         */
        @NameInMap("MuxConfig")
        public AddTemplateResponseBodyTemplateMuxConfig muxConfig;

        /**
         * <p>The name of the template.</p>
         * 
         * <strong>example:</strong>
         * <p>mps-example</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The status of the template.</p>
         * <ul>
         * <li><p><strong>Normal</strong>: The template is normal.</p>
         * </li>
         * <li><p><strong>Deleted</strong>: The template is deleted.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        @NameInMap("State")
        public String state;

        /**
         * <p>The general transcoding configuration.</p>
         */
        @NameInMap("TransConfig")
        public AddTemplateResponseBodyTemplateTransConfig transConfig;

        /**
         * <p>The video codec configuration.</p>
         */
        @NameInMap("Video")
        public AddTemplateResponseBodyTemplateVideo video;

        public static AddTemplateResponseBodyTemplate build(java.util.Map<String, ?> map) throws Exception {
            AddTemplateResponseBodyTemplate self = new AddTemplateResponseBodyTemplate();
            return TeaModel.build(map, self);
        }

        public AddTemplateResponseBodyTemplate setAudio(AddTemplateResponseBodyTemplateAudio audio) {
            this.audio = audio;
            return this;
        }
        public AddTemplateResponseBodyTemplateAudio getAudio() {
            return this.audio;
        }

        public AddTemplateResponseBodyTemplate setContainer(AddTemplateResponseBodyTemplateContainer container) {
            this.container = container;
            return this;
        }
        public AddTemplateResponseBodyTemplateContainer getContainer() {
            return this.container;
        }

        public AddTemplateResponseBodyTemplate setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public AddTemplateResponseBodyTemplate setMuxConfig(AddTemplateResponseBodyTemplateMuxConfig muxConfig) {
            this.muxConfig = muxConfig;
            return this;
        }
        public AddTemplateResponseBodyTemplateMuxConfig getMuxConfig() {
            return this.muxConfig;
        }

        public AddTemplateResponseBodyTemplate setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public AddTemplateResponseBodyTemplate setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public AddTemplateResponseBodyTemplate setTransConfig(AddTemplateResponseBodyTemplateTransConfig transConfig) {
            this.transConfig = transConfig;
            return this;
        }
        public AddTemplateResponseBodyTemplateTransConfig getTransConfig() {
            return this.transConfig;
        }

        public AddTemplateResponseBodyTemplate setVideo(AddTemplateResponseBodyTemplateVideo video) {
            this.video = video;
            return this;
        }
        public AddTemplateResponseBodyTemplateVideo getVideo() {
            return this.video;
        }

    }

}
