// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class ProductVideoGenerationShrinkRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>9:16</p>
     */
    @NameInMap("aspect_ratio")
    public String aspectRatio;

    /**
     * <strong>example:</strong>
     * <p>auto</p>
     */
    @NameInMap("audio_mode")
    public String audioMode;

    /**
     * <strong>example:</strong>
     * <p>15</p>
     */
    @NameInMap("duration")
    public Long duration;

    /**
     * <strong>example:</strong>
     * <p>standard</p>
     */
    @NameInMap("model")
    public String model;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("product_images")
    public String productImagesShrink;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>白色简约陶瓷马克杯</p>
     */
    @NameInMap("product_title")
    public String productTitle;

    /**
     * <strong>example:</strong>
     * <p>720P</p>
     */
    @NameInMap("resolution")
    public String resolution;

    /**
     * <strong>example:</strong>
     * <p>create a dog</p>
     */
    @NameInMap("script")
    public String script;

    public static ProductVideoGenerationShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ProductVideoGenerationShrinkRequest self = new ProductVideoGenerationShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ProductVideoGenerationShrinkRequest setAspectRatio(String aspectRatio) {
        this.aspectRatio = aspectRatio;
        return this;
    }
    public String getAspectRatio() {
        return this.aspectRatio;
    }

    public ProductVideoGenerationShrinkRequest setAudioMode(String audioMode) {
        this.audioMode = audioMode;
        return this;
    }
    public String getAudioMode() {
        return this.audioMode;
    }

    public ProductVideoGenerationShrinkRequest setDuration(Long duration) {
        this.duration = duration;
        return this;
    }
    public Long getDuration() {
        return this.duration;
    }

    public ProductVideoGenerationShrinkRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public ProductVideoGenerationShrinkRequest setProductImagesShrink(String productImagesShrink) {
        this.productImagesShrink = productImagesShrink;
        return this;
    }
    public String getProductImagesShrink() {
        return this.productImagesShrink;
    }

    public ProductVideoGenerationShrinkRequest setProductTitle(String productTitle) {
        this.productTitle = productTitle;
        return this;
    }
    public String getProductTitle() {
        return this.productTitle;
    }

    public ProductVideoGenerationShrinkRequest setResolution(String resolution) {
        this.resolution = resolution;
        return this;
    }
    public String getResolution() {
        return this.resolution;
    }

    public ProductVideoGenerationShrinkRequest setScript(String script) {
        this.script = script;
        return this;
    }
    public String getScript() {
        return this.script;
    }

}
