// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class VodPackagingConfig extends TeaModel {
    /**
     * <p>The DRM encryption provider configuration.</p>
     */
    @NameInMap("DrmProvider")
    public VodPackagingConfigDrmProvider drmProvider;

    /**
     * <p>The manifest name. The value must match the regular expression [A-Za-z0-9_]+ and be up to 128 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>index</p>
     */
    @NameInMap("ManifestName")
    public String manifestName;

    /**
     * <p>The duration of each segment, in seconds. The actual segment duration is rounded to the nearest multiple of the source segment duration. Valid values: 1 to 30.</p>
     * 
     * <strong>example:</strong>
     * <p>6</p>
     */
    @NameInMap("SegmentDuration")
    public Long segmentDuration;

    /**
     * <p>The packaging output stream selection configuration.</p>
     */
    @NameInMap("StreamSelection")
    public VodPackagingConfigStreamSelection streamSelection;

    public static VodPackagingConfig build(java.util.Map<String, ?> map) throws Exception {
        VodPackagingConfig self = new VodPackagingConfig();
        return TeaModel.build(map, self);
    }

    public VodPackagingConfig setDrmProvider(VodPackagingConfigDrmProvider drmProvider) {
        this.drmProvider = drmProvider;
        return this;
    }
    public VodPackagingConfigDrmProvider getDrmProvider() {
        return this.drmProvider;
    }

    public VodPackagingConfig setManifestName(String manifestName) {
        this.manifestName = manifestName;
        return this;
    }
    public String getManifestName() {
        return this.manifestName;
    }

    public VodPackagingConfig setSegmentDuration(Long segmentDuration) {
        this.segmentDuration = segmentDuration;
        return this;
    }
    public Long getSegmentDuration() {
        return this.segmentDuration;
    }

    public VodPackagingConfig setStreamSelection(VodPackagingConfigStreamSelection streamSelection) {
        this.streamSelection = streamSelection;
        return this;
    }
    public VodPackagingConfigStreamSelection getStreamSelection() {
        return this.streamSelection;
    }

    public static class VodPackagingConfigDrmProvider extends TeaModel {
        /**
         * <p>The encryption algorithm. Valid values:</p>
         * <ul>
         * <li>AES_128</li>
         * <li>SAMPLE_AES</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AES_128</p>
         */
        @NameInMap("EncryptionMethod")
        public String encryptionMethod;

        /**
         * <p>The optional 128-bit (16-byte) hexadecimal value, represented by a 32-character string, used with the key for encrypted data blocks. If you do not specify this value, MediaPackage creates a constant initialization vector (IV). Default value: empty. If specified, the value is passed through to the provider as a constant initialization vector.</p>
         * 
         * <strong>example:</strong>
         * <p>0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("IV")
        public String IV;

        /**
         * <p>The DRM system IDs. The number of system IDs is determined by the protocol type used:</p>
         * <ul>
         * <li>DASH: up to two.</li>
         * <li>HLS: one.</li>
         * <li>HLS_CMAF: up to two.
         * Only Apple FairPlay, Google Widevine, and Microsoft PlayReady DRM systems are supported. The corresponding SystemIds are:
         * Apple FairPlay:
         * 94ce86fb-07ff-4f43-adb8-93d2fa968ca2
         * Google Widevine:
         * edef8ba9-79d6-4ace-a3c8-27dcd51d21ed
         * Microsoft PlayReady:
         * 9a04f079-9840-4286-ab92-e65be0885f95.</li>
         * </ul>
         */
        @NameInMap("SystemIds")
        public java.util.List<String> systemIds;

        /**
         * <p>The service URL of the DRM key provider. Specify this parameter based on the provider&quot;s integration plan when configuring DRM encryption.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://drm.example.com/getcontent">https://drm.example.com/getcontent</a></p>
         */
        @NameInMap("Url")
        public String url;

        public static VodPackagingConfigDrmProvider build(java.util.Map<String, ?> map) throws Exception {
            VodPackagingConfigDrmProvider self = new VodPackagingConfigDrmProvider();
            return TeaModel.build(map, self);
        }

        public VodPackagingConfigDrmProvider setEncryptionMethod(String encryptionMethod) {
            this.encryptionMethod = encryptionMethod;
            return this;
        }
        public String getEncryptionMethod() {
            return this.encryptionMethod;
        }

        public VodPackagingConfigDrmProvider setIV(String IV) {
            this.IV = IV;
            return this;
        }
        public String getIV() {
            return this.IV;
        }

        public VodPackagingConfigDrmProvider setSystemIds(java.util.List<String> systemIds) {
            this.systemIds = systemIds;
            return this;
        }
        public java.util.List<String> getSystemIds() {
            return this.systemIds;
        }

        public VodPackagingConfigDrmProvider setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class VodPackagingConfigStreamSelection extends TeaModel {
        /**
         * <p>The maximum video stream bitrate, in bps.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000000</p>
         */
        @NameInMap("MaxVideoBitsPerSecond")
        public Long maxVideoBitsPerSecond;

        /**
         * <p>The minimum video stream bitrate, in bps.</p>
         * 
         * <strong>example:</strong>
         * <p>100000</p>
         */
        @NameInMap("MinVideoBitsPerSecond")
        public Long minVideoBitsPerSecond;

        /**
         * <p>The stream sorting rules. Valid values:</p>
         * <ul>
         * <li>ORIGINAL: Keeps the input ordinal numbers.</li>
         * <li>VIDEO_BITRATE_ASCENDING: Sorts by video stream bitrate in ascending order.</li>
         * <li>VIDEO_BITRATE_DESCENDING: Sorts by video stream bitrate in descending order.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ORIGINAL</p>
         */
        @NameInMap("StreamOrder")
        public String streamOrder;

        public static VodPackagingConfigStreamSelection build(java.util.Map<String, ?> map) throws Exception {
            VodPackagingConfigStreamSelection self = new VodPackagingConfigStreamSelection();
            return TeaModel.build(map, self);
        }

        public VodPackagingConfigStreamSelection setMaxVideoBitsPerSecond(Long maxVideoBitsPerSecond) {
            this.maxVideoBitsPerSecond = maxVideoBitsPerSecond;
            return this;
        }
        public Long getMaxVideoBitsPerSecond() {
            return this.maxVideoBitsPerSecond;
        }

        public VodPackagingConfigStreamSelection setMinVideoBitsPerSecond(Long minVideoBitsPerSecond) {
            this.minVideoBitsPerSecond = minVideoBitsPerSecond;
            return this;
        }
        public Long getMinVideoBitsPerSecond() {
            return this.minVideoBitsPerSecond;
        }

        public VodPackagingConfigStreamSelection setStreamOrder(String streamOrder) {
            this.streamOrder = streamOrder;
            return this;
        }
        public String getStreamOrder() {
            return this.streamOrder;
        }

    }

}
