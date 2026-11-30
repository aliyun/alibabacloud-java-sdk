// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwencreate20261120.models;

import com.aliyun.tea.*;

public class CreateViralReplicaTaskRequest extends TeaModel {
    /**
     * <p>The input materials and customization requirements for the replication task. You must provide a main reference video and product images. You can also add character materials, brand logos, other reference images, and text descriptions.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("input")
    public CreateViralReplicaTaskRequestInput input;

    /**
     * <p>The output requirements for the replicated video. You must specify the resolution, aspect ratio, language, and subtitle toggle. You can also specify the target duration.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("parameters")
    public CreateViralReplicaTaskRequestParameters parameters;

    public static CreateViralReplicaTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateViralReplicaTaskRequest self = new CreateViralReplicaTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateViralReplicaTaskRequest setInput(CreateViralReplicaTaskRequestInput input) {
        this.input = input;
        return this;
    }
    public CreateViralReplicaTaskRequestInput getInput() {
        return this.input;
    }

    public CreateViralReplicaTaskRequest setParameters(CreateViralReplicaTaskRequestParameters parameters) {
        this.parameters = parameters;
        return this;
    }
    public CreateViralReplicaTaskRequestParameters getParameters() {
        return this.parameters;
    }

    public static class CreateViralReplicaTaskRequestInputLogoImage extends TeaModel {
        /**
         * <p>The public HTTP or HTTPS URL of the brand logo image. The file size must not exceed 20 MiB.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/logo.png">https://example.com/logo.png</a></p>
         */
        @NameInMap("url")
        public String url;

        public static CreateViralReplicaTaskRequestInputLogoImage build(java.util.Map<String, ?> map) throws Exception {
            CreateViralReplicaTaskRequestInputLogoImage self = new CreateViralReplicaTaskRequestInputLogoImage();
            return TeaModel.build(map, self);
        }

        public CreateViralReplicaTaskRequestInputLogoImage setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class CreateViralReplicaTaskRequestInputOtherImage extends TeaModel {
        /**
         * <p>The public HTTP or HTTPS URL of the other reference image. The file size must not exceed 20 MiB.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/scene.jpg">https://example.com/scene.jpg</a></p>
         */
        @NameInMap("url")
        public String url;

        public static CreateViralReplicaTaskRequestInputOtherImage build(java.util.Map<String, ?> map) throws Exception {
            CreateViralReplicaTaskRequestInputOtherImage self = new CreateViralReplicaTaskRequestInputOtherImage();
            return TeaModel.build(map, self);
        }

        public CreateViralReplicaTaskRequestInputOtherImage setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class CreateViralReplicaTaskRequestInputProductImages extends TeaModel {
        /**
         * <p>The public HTTP or HTTPS URL of the product image. The size of a single image must not exceed 20 MiB.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/product.jpg">https://example.com/product.jpg</a></p>
         */
        @NameInMap("url")
        public String url;

        public static CreateViralReplicaTaskRequestInputProductImages build(java.util.Map<String, ?> map) throws Exception {
            CreateViralReplicaTaskRequestInputProductImages self = new CreateViralReplicaTaskRequestInputProductImages();
            return TeaModel.build(map, self);
        }

        public CreateViralReplicaTaskRequestInputProductImages setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class CreateViralReplicaTaskRequestInputRoleMaterials extends TeaModel {
        /**
         * <p>The type of the character reference material. image indicates an image, and video indicates a video.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>image</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The public HTTP or HTTPS URL of the character reference material. The size of an image must not exceed 20 MiB. The size of a video must not exceed 200 MiB, and its duration must not exceed 15 seconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/role.jpg">https://example.com/role.jpg</a></p>
         */
        @NameInMap("url")
        public String url;

        public static CreateViralReplicaTaskRequestInputRoleMaterials build(java.util.Map<String, ?> map) throws Exception {
            CreateViralReplicaTaskRequestInputRoleMaterials self = new CreateViralReplicaTaskRequestInputRoleMaterials();
            return TeaModel.build(map, self);
        }

        public CreateViralReplicaTaskRequestInputRoleMaterials setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public CreateViralReplicaTaskRequestInputRoleMaterials setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class CreateViralReplicaTaskRequestInput extends TeaModel {
        /**
         * <p>The optional brand logo image, provided through the url.</p>
         */
        @NameInMap("logoImage")
        public CreateViralReplicaTaskRequestInputLogoImage logoImage;

        /**
         * <p>The optional other reference image, such as a scene image, provided through the url.</p>
         */
        @NameInMap("otherImage")
        public CreateViralReplicaTaskRequestInputOtherImage otherImage;

        /**
         * <p>The list of product images to be displayed in the replicated video. This parameter is required. You can specify 1 to 5 images. For each item, provide the url of the image.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("productImages")
        public java.util.List<CreateViralReplicaTaskRequestInputProductImages> productImages;

        /**
         * <p>The supplementary requirements for the replicated video, such as the product features to be highlighted. This parameter is optional and can contain up to 1,000 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Showcase the provided product</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>The optional list of character reference materials. You can specify up to 3 items in total, including at most 1 video. The remaining items can be images.</p>
         */
        @NameInMap("roleMaterials")
        public java.util.List<CreateViralReplicaTaskRequestInputRoleMaterials> roleMaterials;

        /**
         * <p>The public HTTP or HTTPS URL of the main reference video used to guide the replication. The duration must be greater than 0 and no more than 60 seconds. The file size must not exceed 200 MiB.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/reference.mp4">https://example.com/reference.mp4</a></p>
         */
        @NameInMap("videoUrl")
        public String videoUrl;

        public static CreateViralReplicaTaskRequestInput build(java.util.Map<String, ?> map) throws Exception {
            CreateViralReplicaTaskRequestInput self = new CreateViralReplicaTaskRequestInput();
            return TeaModel.build(map, self);
        }

        public CreateViralReplicaTaskRequestInput setLogoImage(CreateViralReplicaTaskRequestInputLogoImage logoImage) {
            this.logoImage = logoImage;
            return this;
        }
        public CreateViralReplicaTaskRequestInputLogoImage getLogoImage() {
            return this.logoImage;
        }

        public CreateViralReplicaTaskRequestInput setOtherImage(CreateViralReplicaTaskRequestInputOtherImage otherImage) {
            this.otherImage = otherImage;
            return this;
        }
        public CreateViralReplicaTaskRequestInputOtherImage getOtherImage() {
            return this.otherImage;
        }

        public CreateViralReplicaTaskRequestInput setProductImages(java.util.List<CreateViralReplicaTaskRequestInputProductImages> productImages) {
            this.productImages = productImages;
            return this;
        }
        public java.util.List<CreateViralReplicaTaskRequestInputProductImages> getProductImages() {
            return this.productImages;
        }

        public CreateViralReplicaTaskRequestInput setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

        public CreateViralReplicaTaskRequestInput setRoleMaterials(java.util.List<CreateViralReplicaTaskRequestInputRoleMaterials> roleMaterials) {
            this.roleMaterials = roleMaterials;
            return this;
        }
        public java.util.List<CreateViralReplicaTaskRequestInputRoleMaterials> getRoleMaterials() {
            return this.roleMaterials;
        }

        public CreateViralReplicaTaskRequestInput setVideoUrl(String videoUrl) {
            this.videoUrl = videoUrl;
            return this;
        }
        public String getVideoUrl() {
            return this.videoUrl;
        }

    }

    public static class CreateViralReplicaTaskRequestParameters extends TeaModel {
        /**
         * <p>Specifies whether to add an AI watermark to the output video. Set to true to enable this feature, or set to false or omit this parameter to disable it. This feature can be enabled simultaneously with brandWatermark.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("aiWatermark")
        public Boolean aiWatermark;

        /**
         * <p>Specifies whether to add a brand watermark to the output video. Set to true to enable this feature, or set to false or omit this parameter to disable it. This feature can be enabled simultaneously with aiWatermark.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("brandWatermark")
        public Boolean brandWatermark;

        /**
         * <p>The target video duration in seconds. Valid values: integers from 1 to 60. If this parameter is omitted, the duration of the main reference video is rounded up to the nearest whole second.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        @NameInMap("duration")
        public Integer duration;

        /**
         * <p>The language or dialect used in the replicated video. Valid values: zh-CN, yue, dongbei, chongqing, en, ja, ko, es, pt, id, taiwan, shaanxi, sichuan, shanghai, fr, and ar.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>zh-CN</p>
         */
        @NameInMap("language")
        public String language;

        /**
         * <p>The resolution of the output video. Valid values: 720P and 1080P.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>720P</p>
         */
        @NameInMap("resolution")
        public String resolution;

        /**
         * <p>The aspect ratio of the output video. Valid values: 9:16, 16:9, 3:4, 4:3, and 1:1.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>9:16</p>
         */
        @NameInMap("size")
        public String size;

        /**
         * <p>Specifies whether to generate subtitles. Pass a JSON boolean value. true indicates that subtitles are generated, and false indicates that subtitles are not generated.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("subtitle")
        public Boolean subtitle;

        public static CreateViralReplicaTaskRequestParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateViralReplicaTaskRequestParameters self = new CreateViralReplicaTaskRequestParameters();
            return TeaModel.build(map, self);
        }

        public CreateViralReplicaTaskRequestParameters setAiWatermark(Boolean aiWatermark) {
            this.aiWatermark = aiWatermark;
            return this;
        }
        public Boolean getAiWatermark() {
            return this.aiWatermark;
        }

        public CreateViralReplicaTaskRequestParameters setBrandWatermark(Boolean brandWatermark) {
            this.brandWatermark = brandWatermark;
            return this;
        }
        public Boolean getBrandWatermark() {
            return this.brandWatermark;
        }

        public CreateViralReplicaTaskRequestParameters setDuration(Integer duration) {
            this.duration = duration;
            return this;
        }
        public Integer getDuration() {
            return this.duration;
        }

        public CreateViralReplicaTaskRequestParameters setLanguage(String language) {
            this.language = language;
            return this;
        }
        public String getLanguage() {
            return this.language;
        }

        public CreateViralReplicaTaskRequestParameters setResolution(String resolution) {
            this.resolution = resolution;
            return this;
        }
        public String getResolution() {
            return this.resolution;
        }

        public CreateViralReplicaTaskRequestParameters setSize(String size) {
            this.size = size;
            return this;
        }
        public String getSize() {
            return this.size;
        }

        public CreateViralReplicaTaskRequestParameters setSubtitle(Boolean subtitle) {
            this.subtitle = subtitle;
            return this;
        }
        public Boolean getSubtitle() {
            return this.subtitle;
        }

    }

}
