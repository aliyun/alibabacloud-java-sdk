// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class TargetAudio extends TeaModel {
    /**
     * <p>Specifies whether to disable audio processing. Valid values:</p>
     * <ul>
     * <li>true: Disables audio processing. The output file does not contain an audio stream.</li>
     * <li>false: Does not disable audio processing.
     * Default value: false.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DisableAudio")
    public Boolean disableAudio;

    /**
     * <p>The audio processing parameters. This parameter is invalid when the <strong>TranscodeAudio</strong> parameter is empty or <strong>TranscodeAudio.Codec</strong> is set to copy.</p>
     * <blockquote>
     * <p>This parameter is not supported when the API is GenerateVideoPlaylist.</p>
     * </blockquote>
     */
    @NameInMap("FilterAudio")
    public TargetAudioFilterAudio filterAudio;

    /**
     * <p>The list of audio stream index numbers in the source file to be processed. An empty value indicates that the audio stream with the smallest index number (the first audio stream) is processed. This is the default value. An index number greater than 100 indicates that all audio streams are processed.</p>
     * <ul>
     * <li>Example: <code>[0,1]</code> processes the audio streams with index numbers 0 and 1. <code>[1]</code> processes the audio stream with index number 1. <code>[101]</code> processes all audio streams.</li>
     * </ul>
     * <blockquote>
     * <p>Only audio streams with existing index numbers are processed. If the audio stream corresponding to an index number does not exist, the index number is ignored.</p>
     * </blockquote>
     */
    @NameInMap("Stream")
    public java.util.List<Long> stream;

    /**
     * <p>The audio transcoding parameters. An empty value indicates that audio processing is disabled and the output file does not contain an audio stream.</p>
     * <blockquote>
     * <p>Do not disable audio processing by setting this parameter to an empty value.</p>
     * </blockquote>
     */
    @NameInMap("TranscodeAudio")
    public TargetAudioTranscodeAudio transcodeAudio;

    public static TargetAudio build(java.util.Map<String, ?> map) throws Exception {
        TargetAudio self = new TargetAudio();
        return TeaModel.build(map, self);
    }

    public TargetAudio setDisableAudio(Boolean disableAudio) {
        this.disableAudio = disableAudio;
        return this;
    }
    public Boolean getDisableAudio() {
        return this.disableAudio;
    }

    public TargetAudio setFilterAudio(TargetAudioFilterAudio filterAudio) {
        this.filterAudio = filterAudio;
        return this;
    }
    public TargetAudioFilterAudio getFilterAudio() {
        return this.filterAudio;
    }

    public TargetAudio setStream(java.util.List<Long> stream) {
        this.stream = stream;
        return this;
    }
    public java.util.List<Long> getStream() {
        return this.stream;
    }

    public TargetAudio setTranscodeAudio(TargetAudioTranscodeAudio transcodeAudio) {
        this.transcodeAudio = transcodeAudio;
        return this;
    }
    public TargetAudioTranscodeAudio getTranscodeAudio() {
        return this.transcodeAudio;
    }

    public static class TargetAudioFilterAudio extends TeaModel {
        /**
         * <p>Specifies whether to mix all audio tracks into a single track. Valid values:</p>
         * <ul>
         * <li><p>false: No.</p>
         * </li>
         * <li><p>true: Yes.
         * Default value: false.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Mixing")
        public Boolean mixing;

        public static TargetAudioFilterAudio build(java.util.Map<String, ?> map) throws Exception {
            TargetAudioFilterAudio self = new TargetAudioFilterAudio();
            return TeaModel.build(map, self);
        }

        public TargetAudioFilterAudio setMixing(Boolean mixing) {
            this.mixing = mixing;
            return this;
        }
        public Boolean getMixing() {
            return this.mixing;
        }

    }

    public static class TargetAudioTranscodeAudio extends TeaModel {
        /**
         * <p>The audio bitrate. This parameter is mutually exclusive with the <strong>Quality</strong> parameter. Unit: bits per second (bps). Valid values: 1000 to 10000000.</p>
         * 
         * <strong>example:</strong>
         * <p>64000</p>
         */
        @NameInMap("Bitrate")
        public Integer bitrate;

        /**
         * <p>The audio bitrate option. Valid values:</p>
         * <ul>
         * <li>fixed: Always uses the specified target audio bitrate.</li>
         * <li>adaptive: Uses the source audio bitrate if it is lower than the specified target audio bitrate.</li>
         * <li>fall: Returns a failure if the source audio bitrate is lower than the specified target audio bitrate.</li>
         * </ul>
         * <p>Default value:</p>
         * <ul>
         * <li>When the API is CreateMediaConvert, the default value is fixed.</li>
         * <li>When the API is GenerateVideoPlaylist, the default value is adaptive.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter must be set together with the <strong>Bitrate</strong> parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>fixed</p>
         */
        @NameInMap("BitrateOption")
        public String bitrateOption;

        /**
         * <p>The audio sampling bit depth. Valid values: 16 and 24.</p>
         * <blockquote>
         * <p>Notice: This parameter is valid only when <strong>Codec</strong> is set to flac.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>16</p>
         */
        @NameInMap("BitsPerSample")
        public Integer bitsPerSample;

        /**
         * <p>The number of audio channels. By default, the number of channels in the source audio is retained. Valid values: 1 to 8.</p>
         * <blockquote>
         * <p>The number of supported channels varies by format. mp3 supports only mono and stereo. ac3 supports up to 6 channels (5.1). amr supports only mono.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Channel")
        public Integer channel;

        /**
         * <p>The audio encoding format. Valid values:</p>
         * <ul>
         * <li>When the API is CreateMediaConvert: copy (default), mp3, vorbis, aac, flac, ac3, opus, and amr.</li>
         * <li>When the API is GenerateVideoPlaylist: aac (default).</li>
         * </ul>
         * <blockquote>
         * <p>When this parameter is set to copy, the audio streams to be processed are directly copied to the output file. In this case, the other parameters under <strong>TranscodeAudio</strong> are invalid. The copy value cannot be used for audio concatenation and is typically used in remuxing scenarios.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>aac</p>
         */
        @NameInMap("Codec")
        public String codec;

        /**
         * <p>The audio quality. This parameter is mutually exclusive with the <strong>Bitrate</strong> parameter. Valid values: 0 to 100. A larger value indicates higher quality.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("Quality")
        public Integer quality;

        /**
         * <p>The audio sampling rate. Unit: Hz. By default, the sampling rate of the source audio is retained. Valid values: 8000, 12025, 12000, 16000, 22050, 24000, 32000, 44100, 48000, 64000, 88200, and 96000.</p>
         * <blockquote>
         * <p>The supported sampling rates vary by format. mp3 supports only 48 kHz and below. opus supports 8 kHz, 12 kHz, 16 kHz, 24 kHz, and 48 kHz. ac3 supports 32 kHz, 44.1 kHz, and 48 kHz. amr supports only 8 kHz and 16 kHz.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>12050</p>
         */
        @NameInMap("SampleRate")
        public Integer sampleRate;

        /**
         * <p>The audio sampling rate option. Valid values:</p>
         * <ul>
         * <li>fixed: Always uses the specified target audio sampling rate.</li>
         * <li>adaptive: Uses the source audio sampling rate if it is lower than the specified target audio sampling rate.</li>
         * <li>fall: Returns a failure if the source audio sampling rate is lower than the specified target audio sampling rate.</li>
         * </ul>
         * <p>Default value:</p>
         * <ul>
         * <li>When the API is CreateMediaConvert, the default value is fixed.</li>
         * <li>When the API is GenerateVideoPlaylist, the default value is adaptive.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter must be set together with the <strong>SampleRate</strong> parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>fixed</p>
         */
        @NameInMap("SampleRateOption")
        public String sampleRateOption;

        public static TargetAudioTranscodeAudio build(java.util.Map<String, ?> map) throws Exception {
            TargetAudioTranscodeAudio self = new TargetAudioTranscodeAudio();
            return TeaModel.build(map, self);
        }

        public TargetAudioTranscodeAudio setBitrate(Integer bitrate) {
            this.bitrate = bitrate;
            return this;
        }
        public Integer getBitrate() {
            return this.bitrate;
        }

        public TargetAudioTranscodeAudio setBitrateOption(String bitrateOption) {
            this.bitrateOption = bitrateOption;
            return this;
        }
        public String getBitrateOption() {
            return this.bitrateOption;
        }

        public TargetAudioTranscodeAudio setBitsPerSample(Integer bitsPerSample) {
            this.bitsPerSample = bitsPerSample;
            return this;
        }
        public Integer getBitsPerSample() {
            return this.bitsPerSample;
        }

        public TargetAudioTranscodeAudio setChannel(Integer channel) {
            this.channel = channel;
            return this;
        }
        public Integer getChannel() {
            return this.channel;
        }

        public TargetAudioTranscodeAudio setCodec(String codec) {
            this.codec = codec;
            return this;
        }
        public String getCodec() {
            return this.codec;
        }

        public TargetAudioTranscodeAudio setQuality(Integer quality) {
            this.quality = quality;
            return this;
        }
        public Integer getQuality() {
            return this.quality;
        }

        public TargetAudioTranscodeAudio setSampleRate(Integer sampleRate) {
            this.sampleRate = sampleRate;
            return this;
        }
        public Integer getSampleRate() {
            return this.sampleRate;
        }

        public TargetAudioTranscodeAudio setSampleRateOption(String sampleRateOption) {
            this.sampleRateOption = sampleRateOption;
            return this;
        }
        public String getSampleRateOption() {
            return this.sampleRateOption;
        }

    }

}
