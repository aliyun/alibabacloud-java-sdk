// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class GeneralImageGenerationShrinkRequest extends TeaModel {
    /**
     * <p>The task type. Select the generation method. Valid values:   </p>
     * <ul>
     * <li>text_to_image: Generates an image using only text descriptions.   </li>
     * <li>image_to_image: Generates or edits an image based on an existing image.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>text_to_image</p>
     */
    @NameInMap("JobType")
    public String jobType;

    /**
     * <p>The generation mode. The lite mode is faster and more cost-effective. The plus mode produces finer image effects and supports more reference images.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>lite</p>
     */
    @NameInMap("Mode")
    public String mode;

    /**
     * <p>The number of images generated per call. Valid values: 1 to 4. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("N")
    public Integer n;

    /**
     * <p>The specific operation for image generation or editing. Only one operation can be selected. Valid values:</p>
     * <ul>
     * <li>For the general scenario:<ul>
     * <li>general_generate: General generation.</li>
     * <li>outpaint: AI outpainting.</li>
     * </ul>
     * </li>
     * <li>For the product_ecommerce scenario:<ul>
     * <li>scene_generate: Scene image generation.</li>
     * <li>product_replace: Product replacement.</li>
     * </ul>
     * </li>
     * <li>For the cloth_ecommerce scenario:<ul>
     * <li>model_generate: Model image generation.</li>
     * </ul>
     * </li>
     * <li>For both the product_ecommerce and cloth_ecommerce scenarios:<ul>
     * <li>detail_generate: Detail image generation.</li>
     * <li>selling_point_generate: Selling point image generation.</li>
     * <li>scene_variation: Scene variation.</li>
     * <li>subject_extract: Subject extraction.</li>
     * <li>recolor: Recolor.</li>
     * </ul>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>generate_generate</p>
     */
    @NameInMap("Operation")
    public String operation;

    /**
     * <p>The content of the image you want to generate. Enter only one prompt, up to 5,000 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>A white ceramic cup placed in a simple studio background</p>
     */
    @NameInMap("Prompt")
    public String prompt;

    /**
     * <p>Specifies whether automatic optimization is enabled for the entered prompt. When enabled, image details are completed to make the generation effect closer to the description. Default value: true.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("PromptExtend")
    public Boolean promptExtend;

    /**
     * <p>The aspect ratio of the image. Valid values: 1:1, 2:3, 3:2, 4:3, 3:4, 16:9, and 9:16. Default value: 1:1.</p>
     * 
     * <strong>example:</strong>
     * <p>1:1</p>
     */
    @NameInMap("Ratio")
    public String ratio;

    /**
     * <p>The URLs of the reference images. Enter publicly accessible URLs.
     * This parameter is used only when generating images from images. It is not supported for generating images from text.
     * The number of images that can be uploaded varies by mode: up to 3 images in lite mode, and up to 9 images in plus mode.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;<a href="https://example.com/referece.jpg%22%5D">https://example.com/referece.jpg&quot;]</a></p>
     */
    @NameInMap("ReferenceUrl")
    public String referenceUrlShrink;

    /**
     * <p>The resolution of the output image. Valid values: 1K and 2K. Default value: 1K.</p>
     * 
     * <strong>example:</strong>
     * <p>1K</p>
     */
    @NameInMap("Resolution")
    public String resolution;

    /**
     * <p>The scenario. Valid values:</p>
     * <ul>
     * <li>general: General scenario.</li>
     * <li>product_ecommerce: General product scenario.</li>
     * <li>cloth_ecommerce: Apparel and accessories scenario.
     * Only one scenario can be selected.</li>
     * <li>If the task type is text_to_image, only general is supported.</li>
     * <li>If the task type is image_to_image, general, product_ecommerce, and cloth_ecommerce are supported.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>general</p>
     */
    @NameInMap("Scene")
    public String scene;

    /**
     * <p>Specifies whether to add a watermark to the generated image. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Watermark")
    public Boolean watermark;

    public static GeneralImageGenerationShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GeneralImageGenerationShrinkRequest self = new GeneralImageGenerationShrinkRequest();
        return TeaModel.build(map, self);
    }

    public GeneralImageGenerationShrinkRequest setJobType(String jobType) {
        this.jobType = jobType;
        return this;
    }
    public String getJobType() {
        return this.jobType;
    }

    public GeneralImageGenerationShrinkRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public GeneralImageGenerationShrinkRequest setN(Integer n) {
        this.n = n;
        return this;
    }
    public Integer getN() {
        return this.n;
    }

    public GeneralImageGenerationShrinkRequest setOperation(String operation) {
        this.operation = operation;
        return this;
    }
    public String getOperation() {
        return this.operation;
    }

    public GeneralImageGenerationShrinkRequest setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }
    public String getPrompt() {
        return this.prompt;
    }

    public GeneralImageGenerationShrinkRequest setPromptExtend(Boolean promptExtend) {
        this.promptExtend = promptExtend;
        return this;
    }
    public Boolean getPromptExtend() {
        return this.promptExtend;
    }

    public GeneralImageGenerationShrinkRequest setRatio(String ratio) {
        this.ratio = ratio;
        return this;
    }
    public String getRatio() {
        return this.ratio;
    }

    public GeneralImageGenerationShrinkRequest setReferenceUrlShrink(String referenceUrlShrink) {
        this.referenceUrlShrink = referenceUrlShrink;
        return this;
    }
    public String getReferenceUrlShrink() {
        return this.referenceUrlShrink;
    }

    public GeneralImageGenerationShrinkRequest setResolution(String resolution) {
        this.resolution = resolution;
        return this;
    }
    public String getResolution() {
        return this.resolution;
    }

    public GeneralImageGenerationShrinkRequest setScene(String scene) {
        this.scene = scene;
        return this;
    }
    public String getScene() {
        return this.scene;
    }

    public GeneralImageGenerationShrinkRequest setWatermark(Boolean watermark) {
        this.watermark = watermark;
        return this;
    }
    public Boolean getWatermark() {
        return this.watermark;
    }

}
