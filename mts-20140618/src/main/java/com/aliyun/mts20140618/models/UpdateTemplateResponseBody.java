// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class UpdateTemplateResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>5E4FB22E-B9EA-4E24-8FFC-B407EA71QW21</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The transcoding template type.</p>
     */
    @NameInMap("Template")
    public UpdateTemplateResponseBodyTemplate template;

    public static UpdateTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateTemplateResponseBody self = new UpdateTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateTemplateResponseBody setTemplate(UpdateTemplateResponseBodyTemplate template) {
        this.template = template;
        return this;
    }
    public UpdateTemplateResponseBodyTemplate getTemplate() {
        return this.template;
    }

    public static class UpdateTemplateResponseBodyTemplateAudioVolume extends TeaModel {
        /**
         * <p>The target integrated loudness.</p>
         * <ul>
         * <li>This parameter takes effect only when Method is set to dynamic.</li>
         * <li>Unit: dB.</li>
         * <li>Valid values: [-70,-5].</li>
         * <li>Default value: -6.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>-6</p>
         */
        @NameInMap("IntegratedLoudnessTarget")
        public String integratedLoudnessTarget;

        /**
         * <p>The volume increase relative to the input audio.</p>
         * <ul>
         * <li>This parameter takes effect only when Method is set to linear.</li>
         * <li>Unit: dB.</li>
         * <li>Valid values: up to 20 dB.</li>
         * <li>Default value: -20 dB.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>-20</p>
         */
        @NameInMap("Level")
        public String level;

        /**
         * <p>The loudness range relative to the target volume.</p>
         * <ul>
         * <li>This parameter takes effect only when Method is set to dynamic.</li>
         * <li>Unit: dB.</li>
         * <li>Valid values: [1,20].</li>
         * <li>Default value: 8.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("LoudnessRangeTarget")
        public String loudnessRangeTarget;

        /**
         * <p>The volume adjustment method. Valid values:</p>
         * <ul>
         * <li><p><strong>auto</strong>: automatic adjustment.</p>
         * </li>
         * <li><p><strong>dynamic</strong>: dynamic adjustment.</p>
         * </li>
         * <li><p><strong>linear</strong>: linear adjustment.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>auto</p>
         */
        @NameInMap("Method")
        public String method;

        /**
         * <p>The volume adjustment coefficient.</p>
         * <p>This parameter takes effect only when Method is set to adaptive.</p>
         * <p>Valid values: [0,1].</p>
         * <p>Default value: 0.9.</p>
         * 
         * <strong>example:</strong>
         * <p>0.9</p>
         */
        @NameInMap("PeakLevel")
        public String peakLevel;

        /**
         * <p>The peak volume.</p>
         * <ul>
         * <li>This parameter takes effect only when Method is set to dynamic.</li>
         * <li>Unit: dB.</li>
         * <li>Valid values: [-9,0].</li>
         * <li>Default value: -1.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>-1</p>
         */
        @NameInMap("TruePeak")
        public String truePeak;

        public static UpdateTemplateResponseBodyTemplateAudioVolume build(java.util.Map<String, ?> map) throws Exception {
            UpdateTemplateResponseBodyTemplateAudioVolume self = new UpdateTemplateResponseBodyTemplateAudioVolume();
            return TeaModel.build(map, self);
        }

        public UpdateTemplateResponseBodyTemplateAudioVolume setIntegratedLoudnessTarget(String integratedLoudnessTarget) {
            this.integratedLoudnessTarget = integratedLoudnessTarget;
            return this;
        }
        public String getIntegratedLoudnessTarget() {
            return this.integratedLoudnessTarget;
        }

        public UpdateTemplateResponseBodyTemplateAudioVolume setLevel(String level) {
            this.level = level;
            return this;
        }
        public String getLevel() {
            return this.level;
        }

        public UpdateTemplateResponseBodyTemplateAudioVolume setLoudnessRangeTarget(String loudnessRangeTarget) {
            this.loudnessRangeTarget = loudnessRangeTarget;
            return this;
        }
        public String getLoudnessRangeTarget() {
            return this.loudnessRangeTarget;
        }

        public UpdateTemplateResponseBodyTemplateAudioVolume setMethod(String method) {
            this.method = method;
            return this;
        }
        public String getMethod() {
            return this.method;
        }

        public UpdateTemplateResponseBodyTemplateAudioVolume setPeakLevel(String peakLevel) {
            this.peakLevel = peakLevel;
            return this;
        }
        public String getPeakLevel() {
            return this.peakLevel;
        }

        public UpdateTemplateResponseBodyTemplateAudioVolume setTruePeak(String truePeak) {
            this.truePeak = truePeak;
            return this;
        }
        public String getTruePeak() {
            return this.truePeak;
        }

    }

    public static class UpdateTemplateResponseBodyTemplateAudio extends TeaModel {
        /**
         * <p>The audio bitrate of the output file.</p>
         * <ul>
         * <li>Valid values: <strong>[8,1000]</strong>.</li>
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
         * <p>The audio encoding preset. Valid values when <strong>Codec</strong> is set to <strong>aac</strong>:</p>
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
         * <p>The intensity of the independent denoising algorithm.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Qscale")
        public String qscale;

        /**
         * <p>Specifies whether to delete the audio stream.</p>
         * <ul>
         * <li><strong>true</strong>: Deletes the audio stream.</li>
         * <li><strong>false</strong>: Retains the audio stream.</li>
         * <li>Default value: <strong>false</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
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
         * <p>The volume control settings.</p>
         */
        @NameInMap("Volume")
        public UpdateTemplateResponseBodyTemplateAudioVolume volume;

        public static UpdateTemplateResponseBodyTemplateAudio build(java.util.Map<String, ?> map) throws Exception {
            UpdateTemplateResponseBodyTemplateAudio self = new UpdateTemplateResponseBodyTemplateAudio();
            return TeaModel.build(map, self);
        }

        public UpdateTemplateResponseBodyTemplateAudio setBitrate(String bitrate) {
            this.bitrate = bitrate;
            return this;
        }
        public String getBitrate() {
            return this.bitrate;
        }

        public UpdateTemplateResponseBodyTemplateAudio setChannels(String channels) {
            this.channels = channels;
            return this;
        }
        public String getChannels() {
            return this.channels;
        }

        public UpdateTemplateResponseBodyTemplateAudio setCodec(String codec) {
            this.codec = codec;
            return this;
        }
        public String getCodec() {
            return this.codec;
        }

        public UpdateTemplateResponseBodyTemplateAudio setProfile(String profile) {
            this.profile = profile;
            return this;
        }
        public String getProfile() {
            return this.profile;
        }

        public UpdateTemplateResponseBodyTemplateAudio setQscale(String qscale) {
            this.qscale = qscale;
            return this;
        }
        public String getQscale() {
            return this.qscale;
        }

        public UpdateTemplateResponseBodyTemplateAudio setRemove(String remove) {
            this.remove = remove;
            return this;
        }
        public String getRemove() {
            return this.remove;
        }

        public UpdateTemplateResponseBodyTemplateAudio setSamplerate(String samplerate) {
            this.samplerate = samplerate;
            return this;
        }
        public String getSamplerate() {
            return this.samplerate;
        }

        public UpdateTemplateResponseBodyTemplateAudio setVolume(UpdateTemplateResponseBodyTemplateAudioVolume volume) {
            this.volume = volume;
            return this;
        }
        public UpdateTemplateResponseBodyTemplateAudioVolume getVolume() {
            return this.volume;
        }

    }

    public static class UpdateTemplateResponseBodyTemplateContainer extends TeaModel {
        /**
         * <p>The container format.</p>
         * 
         * <strong>example:</strong>
         * <p>mp4</p>
         */
        @NameInMap("Format")
        public String format;

        public static UpdateTemplateResponseBodyTemplateContainer build(java.util.Map<String, ?> map) throws Exception {
            UpdateTemplateResponseBodyTemplateContainer self = new UpdateTemplateResponseBodyTemplateContainer();
            return TeaModel.build(map, self);
        }

        public UpdateTemplateResponseBodyTemplateContainer setFormat(String format) {
            this.format = format;
            return this;
        }
        public String getFormat() {
            return this.format;
        }

    }

    public static class UpdateTemplateResponseBodyTemplateMuxConfigGif extends TeaModel {
        /**
         * <p>The palette color dithering method. Valid values for the dithering algorithm: sierra and bayer.</p>
         * 
         * <strong>example:</strong>
         * <p>bayer</p>
         */
        @NameInMap("DitherMode")
        public String ditherMode;

        /**
         * <p>The pause duration of the last frame. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("FinalDelay")
        public String finalDelay;

        /**
         * <p>The custom palette feature.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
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

        public static UpdateTemplateResponseBodyTemplateMuxConfigGif build(java.util.Map<String, ?> map) throws Exception {
            UpdateTemplateResponseBodyTemplateMuxConfigGif self = new UpdateTemplateResponseBodyTemplateMuxConfigGif();
            return TeaModel.build(map, self);
        }

        public UpdateTemplateResponseBodyTemplateMuxConfigGif setDitherMode(String ditherMode) {
            this.ditherMode = ditherMode;
            return this;
        }
        public String getDitherMode() {
            return this.ditherMode;
        }

        public UpdateTemplateResponseBodyTemplateMuxConfigGif setFinalDelay(String finalDelay) {
            this.finalDelay = finalDelay;
            return this;
        }
        public String getFinalDelay() {
            return this.finalDelay;
        }

        public UpdateTemplateResponseBodyTemplateMuxConfigGif setIsCustomPalette(String isCustomPalette) {
            this.isCustomPalette = isCustomPalette;
            return this;
        }
        public String getIsCustomPalette() {
            return this.isCustomPalette;
        }

        public UpdateTemplateResponseBodyTemplateMuxConfigGif setLoop(String loop) {
            this.loop = loop;
            return this;
        }
        public String getLoop() {
            return this.loop;
        }

    }

    public static class UpdateTemplateResponseBodyTemplateMuxConfigSegment extends TeaModel {
        /**
         * <p>The segment duration. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Duration")
        public String duration;

        public static UpdateTemplateResponseBodyTemplateMuxConfigSegment build(java.util.Map<String, ?> map) throws Exception {
            UpdateTemplateResponseBodyTemplateMuxConfigSegment self = new UpdateTemplateResponseBodyTemplateMuxConfigSegment();
            return TeaModel.build(map, self);
        }

        public UpdateTemplateResponseBodyTemplateMuxConfigSegment setDuration(String duration) {
            this.duration = duration;
            return this;
        }
        public String getDuration() {
            return this.duration;
        }

    }

    public static class UpdateTemplateResponseBodyTemplateMuxConfigWebp extends TeaModel {
        /**
         * <p>The number of loops.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Loop")
        public String loop;

        public static UpdateTemplateResponseBodyTemplateMuxConfigWebp build(java.util.Map<String, ?> map) throws Exception {
            UpdateTemplateResponseBodyTemplateMuxConfigWebp self = new UpdateTemplateResponseBodyTemplateMuxConfigWebp();
            return TeaModel.build(map, self);
        }

        public UpdateTemplateResponseBodyTemplateMuxConfigWebp setLoop(String loop) {
            this.loop = loop;
            return this;
        }
        public String getLoop() {
            return this.loop;
        }

    }

    public static class UpdateTemplateResponseBodyTemplateMuxConfig extends TeaModel {
        /**
         * <p>The muxing configuration for GIF.</p>
         */
        @NameInMap("Gif")
        public UpdateTemplateResponseBodyTemplateMuxConfigGif gif;

        /**
         * <p>The segment configuration.</p>
         */
        @NameInMap("Segment")
        public UpdateTemplateResponseBodyTemplateMuxConfigSegment segment;

        /**
         * <p>The muxing configuration for WebP.</p>
         */
        @NameInMap("Webp")
        public UpdateTemplateResponseBodyTemplateMuxConfigWebp webp;

        public static UpdateTemplateResponseBodyTemplateMuxConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdateTemplateResponseBodyTemplateMuxConfig self = new UpdateTemplateResponseBodyTemplateMuxConfig();
            return TeaModel.build(map, self);
        }

        public UpdateTemplateResponseBodyTemplateMuxConfig setGif(UpdateTemplateResponseBodyTemplateMuxConfigGif gif) {
            this.gif = gif;
            return this;
        }
        public UpdateTemplateResponseBodyTemplateMuxConfigGif getGif() {
            return this.gif;
        }

        public UpdateTemplateResponseBodyTemplateMuxConfig setSegment(UpdateTemplateResponseBodyTemplateMuxConfigSegment segment) {
            this.segment = segment;
            return this;
        }
        public UpdateTemplateResponseBodyTemplateMuxConfigSegment getSegment() {
            return this.segment;
        }

        public UpdateTemplateResponseBodyTemplateMuxConfig setWebp(UpdateTemplateResponseBodyTemplateMuxConfigWebp webp) {
            this.webp = webp;
            return this;
        }
        public UpdateTemplateResponseBodyTemplateMuxConfigWebp getWebp() {
            return this.webp;
        }

    }

    public static class UpdateTemplateResponseBodyTemplateTransConfig extends TeaModel {
        /**
         * <p>The resolution rewriting method. Default value: <strong>none</strong>. Valid values:</p>
         * <ul>
         * <li><p>rescale: range stretching</p>
         * </li>
         * <li><p>crop: batch cropping</p>
         * </li>
         * <li><p>none: no change.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>none</p>
         */
        @NameInMap("AdjDarMethod")
        public String adjDarMethod;

        /**
         * <p>Specifies whether to check the audio bitrate. If the output audio bitrate is greater than the source audio bitrate, the output audio bitrate is considered equal to the source audio bitrate, and the specified audio bitrate parameter does not take effect. The priority of this parameter is lower than that of IsCheckAudioBitrateFail.</p>
         * <ul>
         * <li><strong>true</strong>: Checks the audio bitrate.</li>
         * <li><strong>false</strong>: Does not check the audio bitrate.</li>
         * <li>Default value:<ul>
         * <li>If the parameter is empty and the codec is different from that of the input source: false.</li>
         * <li>If the parameter is empty and the codec is the same as that of the input source: true.</li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsCheckAudioBitrate")
        public String isCheckAudioBitrate;

        /**
         * <p>Specifies whether to check the audio bitrate. The priority of this parameter is higher than that of IsCheckAudioBitrate.</p>
         * <ul>
         * <li><strong>true</strong>: Checks the audio bitrate.</li>
         * <li><strong>false</strong>: Does not check the audio bitrate.</li>
         * <li>Default value: <strong>false</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsCheckAudioBitrateFail")
        public String isCheckAudioBitrateFail;

        /**
         * <p>Specifies whether to check the resolution. If the output resolution is greater than the input resolution (based on width or height), the output resolution is set to the input resolution.</p>
         * <ul>
         * <li><strong>true</strong>: Checks the resolution.</li>
         * <li><strong>false</strong>: Does not check the resolution.</li>
         * <li>Default value: <strong>false</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsCheckReso")
        public String isCheckReso;

        /**
         * <p>Specifies whether to check the resolution. If the output resolution is greater than the input resolution (based on width or height), a transcoding failure is returned.</p>
         * <ul>
         * <li><strong>true</strong>: Checks the resolution.</li>
         * <li><strong>false</strong>: Does not check the resolution.</li>
         * <li>Default value: <strong>false</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsCheckResoFail")
        public String isCheckResoFail;

        /**
         * <p>Specifies whether to check the video bitrate. If the output video bitrate is greater than the input video bitrate, the output video bitrate is set to the input video bitrate.</p>
         * <ul>
         * <li><strong>true</strong>: Checks the video bitrate.</li>
         * <li><strong>false</strong>: Does not check the video bitrate.</li>
         * <li>Default value: <strong>false</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsCheckVideoBitrate")
        public String isCheckVideoBitrate;

        /**
         * <p>Specifies whether to check the video bitrate. The priority of this parameter is higher than that of IsCheckVideoBitrate.</p>
         * <ul>
         * <li><strong>true</strong>: Checks the video bitrate.</li>
         * <li><strong>false</strong>: Does not check the video bitrate.</li>
         * <li>Default value: <strong>false</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsCheckVideoBitrateFail")
        public String isCheckVideoBitrateFail;

        /**
         * <p>The transcoding mode. Default value: <strong>onepass</strong>. Valid values:</p>
         * <ul>
         * <li><p><strong>onepass</strong></p>
         * </li>
         * <li><p><strong>twopass</strong></p>
         * </li>
         * <li><p><strong>CBR</strong></p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>onepass</p>
         */
        @NameInMap("TransMode")
        public String transMode;

        public static UpdateTemplateResponseBodyTemplateTransConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdateTemplateResponseBodyTemplateTransConfig self = new UpdateTemplateResponseBodyTemplateTransConfig();
            return TeaModel.build(map, self);
        }

        public UpdateTemplateResponseBodyTemplateTransConfig setAdjDarMethod(String adjDarMethod) {
            this.adjDarMethod = adjDarMethod;
            return this;
        }
        public String getAdjDarMethod() {
            return this.adjDarMethod;
        }

        public UpdateTemplateResponseBodyTemplateTransConfig setIsCheckAudioBitrate(String isCheckAudioBitrate) {
            this.isCheckAudioBitrate = isCheckAudioBitrate;
            return this;
        }
        public String getIsCheckAudioBitrate() {
            return this.isCheckAudioBitrate;
        }

        public UpdateTemplateResponseBodyTemplateTransConfig setIsCheckAudioBitrateFail(String isCheckAudioBitrateFail) {
            this.isCheckAudioBitrateFail = isCheckAudioBitrateFail;
            return this;
        }
        public String getIsCheckAudioBitrateFail() {
            return this.isCheckAudioBitrateFail;
        }

        public UpdateTemplateResponseBodyTemplateTransConfig setIsCheckReso(String isCheckReso) {
            this.isCheckReso = isCheckReso;
            return this;
        }
        public String getIsCheckReso() {
            return this.isCheckReso;
        }

        public UpdateTemplateResponseBodyTemplateTransConfig setIsCheckResoFail(String isCheckResoFail) {
            this.isCheckResoFail = isCheckResoFail;
            return this;
        }
        public String getIsCheckResoFail() {
            return this.isCheckResoFail;
        }

        public UpdateTemplateResponseBodyTemplateTransConfig setIsCheckVideoBitrate(String isCheckVideoBitrate) {
            this.isCheckVideoBitrate = isCheckVideoBitrate;
            return this;
        }
        public String getIsCheckVideoBitrate() {
            return this.isCheckVideoBitrate;
        }

        public UpdateTemplateResponseBodyTemplateTransConfig setIsCheckVideoBitrateFail(String isCheckVideoBitrateFail) {
            this.isCheckVideoBitrateFail = isCheckVideoBitrateFail;
            return this;
        }
        public String getIsCheckVideoBitrateFail() {
            return this.isCheckVideoBitrateFail;
        }

        public UpdateTemplateResponseBodyTemplateTransConfig setTransMode(String transMode) {
            this.transMode = transMode;
            return this;
        }
        public String getTransMode() {
            return this.transMode;
        }

    }

    public static class UpdateTemplateResponseBodyTemplateVideoBitrateBnd extends TeaModel {
        /**
         * <p>The maximum total bitrate. Unit: Kbps.</p>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        @NameInMap("Max")
        public String max;

        /**
         * <p>The minimum total bitrate. Unit: Kbps.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Min")
        public String min;

        public static UpdateTemplateResponseBodyTemplateVideoBitrateBnd build(java.util.Map<String, ?> map) throws Exception {
            UpdateTemplateResponseBodyTemplateVideoBitrateBnd self = new UpdateTemplateResponseBodyTemplateVideoBitrateBnd();
            return TeaModel.build(map, self);
        }

        public UpdateTemplateResponseBodyTemplateVideoBitrateBnd setMax(String max) {
            this.max = max;
            return this;
        }
        public String getMax() {
            return this.max;
        }

        public UpdateTemplateResponseBodyTemplateVideoBitrateBnd setMin(String min) {
            this.min = min;
            return this;
        }
        public String getMin() {
            return this.min;
        }

    }

    public static class UpdateTemplateResponseBodyTemplateVideoNarrowBand extends TeaModel {
        /**
         * <p>The maximum dynamic bitrate. After this parameter is specified, the average bitrate ranges within (0, 1000000].</p>
         * 
         * <strong>example:</strong>
         * <p>3000</p>
         */
        @NameInMap("Abrmax")
        public Float abrmax;

        /**
         * <p>The maximum multiplier for the upper bitrate limit. After this parameter is specified, the abrmax value does not exceed X times the bitrate of the source video. Valid values: (0, 1.0].</p>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("MaxAbrRatio")
        public Float maxAbrRatio;

        /**
         * <p>The Narrowband HD version. Valid values: 1.0.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("Version")
        public String version;

        public static UpdateTemplateResponseBodyTemplateVideoNarrowBand build(java.util.Map<String, ?> map) throws Exception {
            UpdateTemplateResponseBodyTemplateVideoNarrowBand self = new UpdateTemplateResponseBodyTemplateVideoNarrowBand();
            return TeaModel.build(map, self);
        }

        public UpdateTemplateResponseBodyTemplateVideoNarrowBand setAbrmax(Float abrmax) {
            this.abrmax = abrmax;
            return this;
        }
        public Float getAbrmax() {
            return this.abrmax;
        }

        public UpdateTemplateResponseBodyTemplateVideoNarrowBand setMaxAbrRatio(Float maxAbrRatio) {
            this.maxAbrRatio = maxAbrRatio;
            return this;
        }
        public Float getMaxAbrRatio() {
            return this.maxAbrRatio;
        }

        public UpdateTemplateResponseBodyTemplateVideoNarrowBand setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class UpdateTemplateResponseBodyTemplateVideo extends TeaModel {
        /**
         * <p>The average video bitrate. Unit: Kbps.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("Bitrate")
        public String bitrate;

        /**
         * <p>The average video bitrate range.</p>
         */
        @NameInMap("BitrateBnd")
        public UpdateTemplateResponseBodyTemplateVideoBitrateBnd bitrateBnd;

        /**
         * <p>The buffer size.</p>
         * <ul>
         * <li>Unit: Kb.</li>
         * <li>Default value: <strong>6000</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>6000</p>
         */
        @NameInMap("Bufsize")
        public String bufsize;

        /**
         * <p>The codec format. Default value: <strong>H.264</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>H.264</p>
         */
        @NameInMap("Codec")
        public String codec;

        /**
         * <p>The constant rate factor (CRF) for bitrate and quality control.</p>
         * <ul>
         * <li>Default value: If the encoding format is H.264, the default value is <strong>23</strong>. If the encoding format is H.265, the default value is <strong>26</strong>.</li>
         * <li>If Crf is specified, the Bitrate parameter becomes invalid.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        @NameInMap("Crf")
        public String crf;

        /**
         * <p>The video cropping mode. Two modes are supported:</p>
         * <ul>
         * <li><strong>Automatic black border detection and cropping</strong>: Set the value to &quot;border&quot;.</li>
         * <li><strong>Custom cropping</strong>: Crop the video by using a custom format. Parameter format: width:height:left:top. Example: 1280:800:0:140.</li>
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
         * <p>The frame rate.</p>
         * <ul>
         * <li>If the frame rate of the input file exceeds 60, the value 60 is used.</li>
         * <li>Default value: <strong>the frame rate of the input file</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>25</p>
         */
        @NameInMap("Fps")
        public String fps;

        /**
         * <p>The maximum number of frames between keyframes. Default value: <strong>250</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Gop")
        public String gop;

        /**
         * <p>Specifies whether to enable the HDR to SDR conversion feature. When enabled, HDR videos are converted to SDR videos.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Hdr2sdr")
        public String hdr2sdr;

        /**
         * <p>The height.</p>
         * <ul>
         * <li>Unit: px.</li>
         * <li>Default value: <strong>the original height of the video</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>800</p>
         */
        @NameInMap("Height")
        public String height;

        /**
         * <p>Specifies whether to enable the adaptive landscape and portrait mode (long and short edge mode).</p>
         * <ul>
         * <li>The width of the transcoded output corresponds to the long edge of the input video (the height for portrait videos), and the height corresponds to the short edge (the width for portrait videos).</li>
         * <li><strong>true</strong>: Enabled.</li>
         * <li><strong>false</strong>: Disabled.</li>
         * <li>Default value: <strong>false</strong>.</li>
         * </ul>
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
         * <p>The Narrowband HD settings.</p>
         */
        @NameInMap("NarrowBand")
        public UpdateTemplateResponseBodyTemplateVideoNarrowBand narrowBand;

        /**
         * <p>The black border padding for the video.  </p>
         * <ul>
         * <li><p>Parameter format: width:height:left:top.</p>
         * </li>
         * <li><p>Example: 1280:800:0:140.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1280:800:0:140</p>
         */
        @NameInMap("Pad")
        public String pad;

        /**
         * <p>The video color format. Valid values: standard color formats such as yuv420p and yuvj420p.</p>
         * 
         * <strong>example:</strong>
         * <p>yuv420p</p>
         */
        @NameInMap("PixFmt")
        public String pixFmt;

        /**
         * <p>The video algorithm preset. Default value: <strong>medium</strong>. Valid values:</p>
         * <ul>
         * <li><p><strong>veryfast</strong>: ultra fast.</p>
         * </li>
         * <li><p><strong>fast</strong>: fast.</p>
         * </li>
         * <li><p><strong>medium</strong>: medium.</p>
         * </li>
         * <li><p><strong>slow</strong>: slow.</p>
         * </li>
         * <li><p><strong>slower</strong>: ultra slow.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>medium</p>
         */
        @NameInMap("Preset")
        public String preset;

        /**
         * <p>The encoding profile.</p>
         * <ul>
         * <li><strong>baseline</strong>: For mobile devices.</li>
         * <li><strong>main</strong>: For standard-resolution devices.</li>
         * <li><strong>high</strong>: For high-resolution devices.</li>
         * <li>Default value: <strong>high</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>high</p>
         */
        @NameInMap("Profile")
        public String profile;

        /**
         * <p>The intensity of the independent denoising algorithm.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Qscale")
        public String qscale;

        /**
         * <p>Specifies whether to delete the video stream.	</p>
         * <ul>
         * <li><strong>true</strong>: Deletes the video stream.</li>
         * <li><strong>false</strong>: Retains the video stream.</li>
         * <li>Default value: <strong>false</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Remove")
        public String remove;

        /**
         * <p>The resolution adjustment priority.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ResoPriority")
        public String resoPriority;

        /**
         * <p>The scan mode. Valid values:</p>
         * <ul>
         * <li><p><strong>interlaced</strong>: interlaced scan.</p>
         * </li>
         * <li><p><strong>progressive</strong>: progressive scan.</p>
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
         * <li>Unit: px.</li>
         * <li>Default value: <strong>the original width of the video</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>256</p>
         */
        @NameInMap("Width")
        public String width;

        public static UpdateTemplateResponseBodyTemplateVideo build(java.util.Map<String, ?> map) throws Exception {
            UpdateTemplateResponseBodyTemplateVideo self = new UpdateTemplateResponseBodyTemplateVideo();
            return TeaModel.build(map, self);
        }

        public UpdateTemplateResponseBodyTemplateVideo setBitrate(String bitrate) {
            this.bitrate = bitrate;
            return this;
        }
        public String getBitrate() {
            return this.bitrate;
        }

        public UpdateTemplateResponseBodyTemplateVideo setBitrateBnd(UpdateTemplateResponseBodyTemplateVideoBitrateBnd bitrateBnd) {
            this.bitrateBnd = bitrateBnd;
            return this;
        }
        public UpdateTemplateResponseBodyTemplateVideoBitrateBnd getBitrateBnd() {
            return this.bitrateBnd;
        }

        public UpdateTemplateResponseBodyTemplateVideo setBufsize(String bufsize) {
            this.bufsize = bufsize;
            return this;
        }
        public String getBufsize() {
            return this.bufsize;
        }

        public UpdateTemplateResponseBodyTemplateVideo setCodec(String codec) {
            this.codec = codec;
            return this;
        }
        public String getCodec() {
            return this.codec;
        }

        public UpdateTemplateResponseBodyTemplateVideo setCrf(String crf) {
            this.crf = crf;
            return this;
        }
        public String getCrf() {
            return this.crf;
        }

        public UpdateTemplateResponseBodyTemplateVideo setCrop(String crop) {
            this.crop = crop;
            return this;
        }
        public String getCrop() {
            return this.crop;
        }

        public UpdateTemplateResponseBodyTemplateVideo setDegrain(String degrain) {
            this.degrain = degrain;
            return this;
        }
        public String getDegrain() {
            return this.degrain;
        }

        public UpdateTemplateResponseBodyTemplateVideo setFps(String fps) {
            this.fps = fps;
            return this;
        }
        public String getFps() {
            return this.fps;
        }

        public UpdateTemplateResponseBodyTemplateVideo setGop(String gop) {
            this.gop = gop;
            return this;
        }
        public String getGop() {
            return this.gop;
        }

        public UpdateTemplateResponseBodyTemplateVideo setHdr2sdr(String hdr2sdr) {
            this.hdr2sdr = hdr2sdr;
            return this;
        }
        public String getHdr2sdr() {
            return this.hdr2sdr;
        }

        public UpdateTemplateResponseBodyTemplateVideo setHeight(String height) {
            this.height = height;
            return this;
        }
        public String getHeight() {
            return this.height;
        }

        public UpdateTemplateResponseBodyTemplateVideo setLongShortMode(String longShortMode) {
            this.longShortMode = longShortMode;
            return this;
        }
        public String getLongShortMode() {
            return this.longShortMode;
        }

        public UpdateTemplateResponseBodyTemplateVideo setMaxFps(String maxFps) {
            this.maxFps = maxFps;
            return this;
        }
        public String getMaxFps() {
            return this.maxFps;
        }

        public UpdateTemplateResponseBodyTemplateVideo setMaxrate(String maxrate) {
            this.maxrate = maxrate;
            return this;
        }
        public String getMaxrate() {
            return this.maxrate;
        }

        public UpdateTemplateResponseBodyTemplateVideo setNarrowBand(UpdateTemplateResponseBodyTemplateVideoNarrowBand narrowBand) {
            this.narrowBand = narrowBand;
            return this;
        }
        public UpdateTemplateResponseBodyTemplateVideoNarrowBand getNarrowBand() {
            return this.narrowBand;
        }

        public UpdateTemplateResponseBodyTemplateVideo setPad(String pad) {
            this.pad = pad;
            return this;
        }
        public String getPad() {
            return this.pad;
        }

        public UpdateTemplateResponseBodyTemplateVideo setPixFmt(String pixFmt) {
            this.pixFmt = pixFmt;
            return this;
        }
        public String getPixFmt() {
            return this.pixFmt;
        }

        public UpdateTemplateResponseBodyTemplateVideo setPreset(String preset) {
            this.preset = preset;
            return this;
        }
        public String getPreset() {
            return this.preset;
        }

        public UpdateTemplateResponseBodyTemplateVideo setProfile(String profile) {
            this.profile = profile;
            return this;
        }
        public String getProfile() {
            return this.profile;
        }

        public UpdateTemplateResponseBodyTemplateVideo setQscale(String qscale) {
            this.qscale = qscale;
            return this;
        }
        public String getQscale() {
            return this.qscale;
        }

        public UpdateTemplateResponseBodyTemplateVideo setRemove(String remove) {
            this.remove = remove;
            return this;
        }
        public String getRemove() {
            return this.remove;
        }

        public UpdateTemplateResponseBodyTemplateVideo setResoPriority(String resoPriority) {
            this.resoPriority = resoPriority;
            return this;
        }
        public String getResoPriority() {
            return this.resoPriority;
        }

        public UpdateTemplateResponseBodyTemplateVideo setScanMode(String scanMode) {
            this.scanMode = scanMode;
            return this;
        }
        public String getScanMode() {
            return this.scanMode;
        }

        public UpdateTemplateResponseBodyTemplateVideo setWidth(String width) {
            this.width = width;
            return this;
        }
        public String getWidth() {
            return this.width;
        }

    }

    public static class UpdateTemplateResponseBodyTemplate extends TeaModel {
        /**
         * <p>The audio codec configuration.</p>
         */
        @NameInMap("Audio")
        public UpdateTemplateResponseBodyTemplateAudio audio;

        /**
         * <p>The container.</p>
         */
        @NameInMap("Container")
        public UpdateTemplateResponseBodyTemplateContainer container;

        /**
         * <p>The transcoding template ID.</p>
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
        public UpdateTemplateResponseBodyTemplateMuxConfig muxConfig;

        /**
         * <p>The template name.</p>
         * 
         * <strong>example:</strong>
         * <p>MPS-example</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The status of the template.</p>
         * <ul>
         * <li><p><strong>Normal</strong>: Normal.</p>
         * </li>
         * <li><p><strong>Deleted</strong>: Deleted.</p>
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
        public UpdateTemplateResponseBodyTemplateTransConfig transConfig;

        /**
         * <p>The video codec configuration.</p>
         */
        @NameInMap("Video")
        public UpdateTemplateResponseBodyTemplateVideo video;

        public static UpdateTemplateResponseBodyTemplate build(java.util.Map<String, ?> map) throws Exception {
            UpdateTemplateResponseBodyTemplate self = new UpdateTemplateResponseBodyTemplate();
            return TeaModel.build(map, self);
        }

        public UpdateTemplateResponseBodyTemplate setAudio(UpdateTemplateResponseBodyTemplateAudio audio) {
            this.audio = audio;
            return this;
        }
        public UpdateTemplateResponseBodyTemplateAudio getAudio() {
            return this.audio;
        }

        public UpdateTemplateResponseBodyTemplate setContainer(UpdateTemplateResponseBodyTemplateContainer container) {
            this.container = container;
            return this;
        }
        public UpdateTemplateResponseBodyTemplateContainer getContainer() {
            return this.container;
        }

        public UpdateTemplateResponseBodyTemplate setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public UpdateTemplateResponseBodyTemplate setMuxConfig(UpdateTemplateResponseBodyTemplateMuxConfig muxConfig) {
            this.muxConfig = muxConfig;
            return this;
        }
        public UpdateTemplateResponseBodyTemplateMuxConfig getMuxConfig() {
            return this.muxConfig;
        }

        public UpdateTemplateResponseBodyTemplate setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateTemplateResponseBodyTemplate setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public UpdateTemplateResponseBodyTemplate setTransConfig(UpdateTemplateResponseBodyTemplateTransConfig transConfig) {
            this.transConfig = transConfig;
            return this;
        }
        public UpdateTemplateResponseBodyTemplateTransConfig getTransConfig() {
            return this.transConfig;
        }

        public UpdateTemplateResponseBodyTemplate setVideo(UpdateTemplateResponseBodyTemplateVideo video) {
            this.video = video;
            return this;
        }
        public UpdateTemplateResponseBodyTemplateVideo getVideo() {
            return this.video;
        }

    }

}
