// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class TargetSubtitle extends TeaModel {
    /**
     * <p>Specifies whether to disable subtitle processing. Valid values:</p>
     * <ul>
     * <li>true: Disables subtitle processing. Subtitles will not be included in the output file.</li>
     * <li>false: Does not disable subtitle processing. Default value.</li>
     * </ul>
     * <blockquote>
     * <p>When the API operation is GenerateVideoPlaylist and subtitles are generated, this field is required and must be set to false.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DisableSubtitle")
    public Boolean disableSubtitle;

    /**
     * <p>The subtitle extraction configuration.</p>
     * <blockquote>
     * <p>When the API operation is GenerateVideoPlaylist, this field is not supported.</p>
     * </blockquote>
     */
    @NameInMap("ExtractSubtitle")
    public TargetSubtitleExtractSubtitle extractSubtitle;

    /**
     * <p>The list of subtitle stream index numbers in the source file to be processed. An empty value (default) or an index number greater than 100 indicates that all subtitle streams are processed.</p>
     * <ul>
     * <li>Example: <code>[0,1]</code> processes the subtitle streams with index numbers 0 and 1; <code>[1]</code> processes the subtitle stream with index number 1; <code>[101]</code> processes all subtitle streams.</li>
     * </ul>
     * <blockquote>
     * <p>Only subtitle streams with existing index numbers are processed. If a subtitle stream corresponding to an index number does not exist, the index number is ignored.</p>
     * </blockquote>
     */
    @NameInMap("Stream")
    public java.util.List<Integer> stream;

    public static TargetSubtitle build(java.util.Map<String, ?> map) throws Exception {
        TargetSubtitle self = new TargetSubtitle();
        return TeaModel.build(map, self);
    }

    public TargetSubtitle setDisableSubtitle(Boolean disableSubtitle) {
        this.disableSubtitle = disableSubtitle;
        return this;
    }
    public Boolean getDisableSubtitle() {
        return this.disableSubtitle;
    }

    public TargetSubtitle setExtractSubtitle(TargetSubtitleExtractSubtitle extractSubtitle) {
        this.extractSubtitle = extractSubtitle;
        return this;
    }
    public TargetSubtitleExtractSubtitle getExtractSubtitle() {
        return this.extractSubtitle;
    }

    public TargetSubtitle setStream(java.util.List<Integer> stream) {
        this.stream = stream;
        return this;
    }
    public java.util.List<Integer> getStream() {
        return this.stream;
    }

    public static class TargetSubtitleExtractSubtitle extends TeaModel {
        /**
         * <p>The output format for subtitle extraction. Valid values:</p>
         * <ul>
         * <li>ass</li>
         * <li>srt</li>
         * <li>webvtt</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>webvtt</p>
         */
        @NameInMap("Format")
        public String format;

        /**
         * <p>The OSS URL prefix for saving extracted subtitles.
         * The URL format is oss://bucket/object, where bucket is the name of the OSS bucket that resides in the same region as the current project, and object is the full path of the file including the file name extension.</p>
         * <ul>
         * <li>Example: If the URI is oss://examplebucket/outputSubtitle, multiple OSS files with URLs in the format of oss://examplebucket/outputSubtitle_${index}.${ext} are generated, where ${ext} is the file name extension of the subtitle file, and ${index} is the 0-based sequence number of the generated subtitle file corresponding to the subtitle stream of the source video.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>oss://test-bucket/extractsubtitle</p>
         */
        @NameInMap("URI")
        public String URI;

        public static TargetSubtitleExtractSubtitle build(java.util.Map<String, ?> map) throws Exception {
            TargetSubtitleExtractSubtitle self = new TargetSubtitleExtractSubtitle();
            return TeaModel.build(map, self);
        }

        public TargetSubtitleExtractSubtitle setFormat(String format) {
            this.format = format;
            return this;
        }
        public String getFormat() {
            return this.format;
        }

        public TargetSubtitleExtractSubtitle setURI(String URI) {
            this.URI = URI;
            return this;
        }
        public String getURI() {
            return this.URI;
        }

    }

}
