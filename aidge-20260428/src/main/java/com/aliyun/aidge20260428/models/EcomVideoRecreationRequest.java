// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class EcomVideoRecreationRequest extends TeaModel {
    /**
     * <p>The input parameters for video recreation.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Input")
    public EcomVideoRecreationRequestInput input;

    /**
     * <p>The output specifications and subtitle configuration for the final video.</p>
     */
    @NameInMap("Output")
    public EcomVideoRecreationRequestOutput output;

    public static EcomVideoRecreationRequest build(java.util.Map<String, ?> map) throws Exception {
        EcomVideoRecreationRequest self = new EcomVideoRecreationRequest();
        return TeaModel.build(map, self);
    }

    public EcomVideoRecreationRequest setInput(EcomVideoRecreationRequestInput input) {
        this.input = input;
        return this;
    }
    public EcomVideoRecreationRequestInput getInput() {
        return this.input;
    }

    public EcomVideoRecreationRequest setOutput(EcomVideoRecreationRequestOutput output) {
        this.output = output;
        return this;
    }
    public EcomVideoRecreationRequestOutput getOutput() {
        return this.output;
    }

    public static class EcomVideoRecreationRequestInputProductInfo extends TeaModel {
        /**
         * <p>The product category.<br>Example: Women&quot;s clothing/Sun protection clothing</p>
         * 
         * <strong>example:</strong>
         * <p>Women&quot;s clothing/sun protection clothing</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>The actual product information (such as SKU, brand, color, material, size, specifications, logo, and usage instructions), used to constrain voiceover facts.<br>Example: Pale yellow, cooling fabric, sun protection down to the back of the hand, UPF50+</p>
         * 
         * <strong>example:</strong>
         * <p>Light moon yellow, cool-touch fabric, sun protection extending to the back of the hand, UPF50+</p>
         */
        @NameInMap("Detail")
        public String detail;

        /**
         * <p>Required for product replacement. The name of the target product to be replaced. Maximum length: 200 characters.<br>Example: Pale yellow cooling sun protection clothing</p>
         * 
         * <strong>example:</strong>
         * <p>Light moon yellow cool-touch sun protection clothing</p>
         */
        @NameInMap("Title")
        public String title;

        public static EcomVideoRecreationRequestInputProductInfo build(java.util.Map<String, ?> map) throws Exception {
            EcomVideoRecreationRequestInputProductInfo self = new EcomVideoRecreationRequestInputProductInfo();
            return TeaModel.build(map, self);
        }

        public EcomVideoRecreationRequestInputProductInfo setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public EcomVideoRecreationRequestInputProductInfo setDetail(String detail) {
            this.detail = detail;
            return this;
        }
        public String getDetail() {
            return this.detail;
        }

        public EcomVideoRecreationRequestInputProductInfo setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class EcomVideoRecreationRequestInput extends TeaModel {
        /**
         * <p>The description or supplementary constraints for the target person during person replacement. Length: 1 to 500 characters. Required when PersonReferenceImageUrls is not provided.<br>Example: The target person is an adult male, retaining the original clothing and actions.</p>
         * 
         * <strong>example:</strong>
         * <p>The target character is an adult male, with the original costume and movements preserved.</p>
         */
        @NameInMap("ChangeDescription")
        public String changeDescription;

        /**
         * <p>The replacement mode. Valid values: product_replacement (default) and person_replacement.</p>
         * 
         * <strong>example:</strong>
         * <p>product_replacement</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>The URLs of the reference images for the target person during person replacement. You can provide 1 to 5 images, which must be of the same person. We recommend arranging them in the order of facial close-up, front, 45-degree angle, side, and back.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;<a href="https://example.com/person.jpg%22%5D">https://example.com/person.jpg&quot;]</a></p>
         */
        @NameInMap("PersonReferenceImageUrls")
        public java.util.List<String> personReferenceImageUrls;

        /**
         * <p>Required for product replacement. The URL of the target product image. You can upload 1 to 8 images for the same SKU. If more than 8 images are passed, only the first 8 images are used. We recommend that the subject is clear, unoccluded, and has a clean background.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;<a href="https://example.com/product.png%22%5D">https://example.com/product.png&quot;]</a></p>
         */
        @NameInMap("ProductImageUrls")
        public java.util.List<String> productImageUrls;

        /**
         * <p>The target product information. We recommend that you fill in this field to improve voiceover accuracy.</p>
         */
        @NameInMap("ProductInfo")
        public EcomVideoRecreationRequestInputProductInfo productInfo;

        /**
         * <p>The generation mode. Default value: reference. Valid values: reference (directly references the original video) and rebuild (deconstructs the original video before regenerating). The reference mode only supports input videos up to 60 seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>reference</p>
         */
        @NameInMap("RecreateMode")
        public String recreateMode;

        /**
         * <p>The HTTP(S) URL of the reference video. The duration ranges from 2 to 360 seconds. The URL must remain accessible during task execution. We recommend a validity period of no less than 24 hours.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/source.mp4">https://example.com/source.mp4</a></p>
         */
        @NameInMap("SourceVideoUrl")
        public String sourceVideoUrl;

        public static EcomVideoRecreationRequestInput build(java.util.Map<String, ?> map) throws Exception {
            EcomVideoRecreationRequestInput self = new EcomVideoRecreationRequestInput();
            return TeaModel.build(map, self);
        }

        public EcomVideoRecreationRequestInput setChangeDescription(String changeDescription) {
            this.changeDescription = changeDescription;
            return this;
        }
        public String getChangeDescription() {
            return this.changeDescription;
        }

        public EcomVideoRecreationRequestInput setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public EcomVideoRecreationRequestInput setPersonReferenceImageUrls(java.util.List<String> personReferenceImageUrls) {
            this.personReferenceImageUrls = personReferenceImageUrls;
            return this;
        }
        public java.util.List<String> getPersonReferenceImageUrls() {
            return this.personReferenceImageUrls;
        }

        public EcomVideoRecreationRequestInput setProductImageUrls(java.util.List<String> productImageUrls) {
            this.productImageUrls = productImageUrls;
            return this;
        }
        public java.util.List<String> getProductImageUrls() {
            return this.productImageUrls;
        }

        public EcomVideoRecreationRequestInput setProductInfo(EcomVideoRecreationRequestInputProductInfo productInfo) {
            this.productInfo = productInfo;
            return this;
        }
        public EcomVideoRecreationRequestInputProductInfo getProductInfo() {
            return this.productInfo;
        }

        public EcomVideoRecreationRequestInput setRecreateMode(String recreateMode) {
            this.recreateMode = recreateMode;
            return this;
        }
        public String getRecreateMode() {
            return this.recreateMode;
        }

        public EcomVideoRecreationRequestInput setSourceVideoUrl(String sourceVideoUrl) {
            this.sourceVideoUrl = sourceVideoUrl;
            return this;
        }
        public String getSourceVideoUrl() {
            return this.sourceVideoUrl;
        }

    }

    public static class EcomVideoRecreationRequestOutputSubtitles extends TeaModel {
        /**
         * <p>Specifies whether to enable subtitles.</p>
         */
        @NameInMap("Enabled")
        public Boolean enabled;

        public static EcomVideoRecreationRequestOutputSubtitles build(java.util.Map<String, ?> map) throws Exception {
            EcomVideoRecreationRequestOutputSubtitles self = new EcomVideoRecreationRequestOutputSubtitles();
            return TeaModel.build(map, self);
        }

        public EcomVideoRecreationRequestOutputSubtitles setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class EcomVideoRecreationRequestOutput extends TeaModel {
        /**
         * <p>The target duration in seconds. In reference mode, the input value is ignored and forced to -1, following the original video duration. In rebuild mode, you can pass an integer from 5 to 60 seconds, or pass -1 for automatic duration.</p>
         * 
         * <strong>example:</strong>
         * <p>-1</p>
         */
        @NameInMap("Duration")
        public Integer duration;

        /**
         * <p>The output resolution. Default value: 720p.</p>
         * 
         * <strong>example:</strong>
         * <p>720p、1080p</p>
         */
        @NameInMap("Quality")
        public String quality;

        /**
         * <p>The output aspect ratio. Default value: auto (automatically matches the original video).</p>
         * 
         * <strong>example:</strong>
         * <p>auto、9:16、3:4、1:1、4:3、16:9</p>
         */
        @NameInMap("Ratio")
        public String ratio;

        /**
         * <p>The subtitle settings.</p>
         */
        @NameInMap("Subtitles")
        public EcomVideoRecreationRequestOutputSubtitles subtitles;

        public static EcomVideoRecreationRequestOutput build(java.util.Map<String, ?> map) throws Exception {
            EcomVideoRecreationRequestOutput self = new EcomVideoRecreationRequestOutput();
            return TeaModel.build(map, self);
        }

        public EcomVideoRecreationRequestOutput setDuration(Integer duration) {
            this.duration = duration;
            return this;
        }
        public Integer getDuration() {
            return this.duration;
        }

        public EcomVideoRecreationRequestOutput setQuality(String quality) {
            this.quality = quality;
            return this;
        }
        public String getQuality() {
            return this.quality;
        }

        public EcomVideoRecreationRequestOutput setRatio(String ratio) {
            this.ratio = ratio;
            return this;
        }
        public String getRatio() {
            return this.ratio;
        }

        public EcomVideoRecreationRequestOutput setSubtitles(EcomVideoRecreationRequestOutputSubtitles subtitles) {
            this.subtitles = subtitles;
            return this;
        }
        public EcomVideoRecreationRequestOutputSubtitles getSubtitles() {
            return this.subtitles;
        }

    }

}
