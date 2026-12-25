// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class ProductVideoGenerationRequest extends TeaModel {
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
    public java.util.List<String> productImages;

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

    public static ProductVideoGenerationRequest build(java.util.Map<String, ?> map) throws Exception {
        ProductVideoGenerationRequest self = new ProductVideoGenerationRequest();
        return TeaModel.build(map, self);
    }

    public ProductVideoGenerationRequest setAspectRatio(String aspectRatio) {
        this.aspectRatio = aspectRatio;
        return this;
    }
    public String getAspectRatio() {
        return this.aspectRatio;
    }

    public ProductVideoGenerationRequest setAudioMode(String audioMode) {
        this.audioMode = audioMode;
        return this;
    }
    public String getAudioMode() {
        return this.audioMode;
    }

    public ProductVideoGenerationRequest setDuration(Long duration) {
        this.duration = duration;
        return this;
    }
    public Long getDuration() {
        return this.duration;
    }

    public ProductVideoGenerationRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public ProductVideoGenerationRequest setProductImages(java.util.List<String> productImages) {
        this.productImages = productImages;
        return this;
    }
    public java.util.List<String> getProductImages() {
        return this.productImages;
    }

    public ProductVideoGenerationRequest setProductTitle(String productTitle) {
        this.productTitle = productTitle;
        return this;
    }
    public String getProductTitle() {
        return this.productTitle;
    }

    public ProductVideoGenerationRequest setResolution(String resolution) {
        this.resolution = resolution;
        return this;
    }
    public String getResolution() {
        return this.resolution;
    }

    public ProductVideoGenerationRequest setScript(String script) {
        this.script = script;
        return this;
    }
    public String getScript() {
        return this.script;
    }

}
